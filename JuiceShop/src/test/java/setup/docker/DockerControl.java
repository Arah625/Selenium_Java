package setup.docker;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.CreateContainerResponse;
import com.github.dockerjava.api.model.*;
import com.github.dockerjava.core.DefaultDockerClientConfig;
import com.github.dockerjava.core.DockerClientBuilder;
import com.github.dockerjava.core.DockerClientConfig;
import com.github.dockerjava.httpclient5.ApacheDockerHttpClient;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class DockerControl {

    private static final String IMAGE_NAME = "arah625/juice-shop:latest";
    private static final String CONTAINER_NAME = "nifty_rosalind";
    private static final String VOLUME_NAME = "juice-shop-data";
    private static String containerId; // Tracks the container ID

    // Method to create and configure the DockerClient
    private static DockerClient createDockerClient() {
        DockerClientConfig config = DefaultDockerClientConfig.createDefaultConfigBuilder()
                                                             .withDockerHost("tcp://localhost:2375") // Adjust this to your Docker daemon TCP endpoint
                                                             .build();

        return DockerClientBuilder.getInstance(config)
                                  .withDockerHttpClient(new ApacheDockerHttpClient.Builder()
                                          .dockerHost(config.getDockerHost())
                                          .sslConfig(config.getSSLConfig())
                                          .maxConnections(100)
                                          .connectionTimeout(Duration.ofSeconds(30))
                                          .responseTimeout(Duration.ofSeconds(45))
                                          .build())
                                  .build();
    }

    // Method to create and start the Docker container
    private static void createAndStartContainer(DockerClient dockerClient) throws InterruptedException {
        PortBinding portBinding = new PortBinding(Ports.Binding.bindPort(3000), ExposedPort.tcp(3000));
        HostConfig hostConfig = HostConfig.newHostConfig()
                                          .withPortBindings(portBinding)
                                          .withBinds(new Bind(VOLUME_NAME, new Volume("/juice-shop/data")));

        CreateContainerResponse containerResponse = dockerClient.createContainerCmd(IMAGE_NAME)
                                                                .withName(CONTAINER_NAME)
                                                                .withExposedPorts(ExposedPort.tcp(3000))
                                                                .withHostConfig(hostConfig)
                                                                .exec();
        containerId = containerResponse.getId();
        dockerClient.startContainerCmd(containerId).exec();
        System.out.println("Started OWASP Juice Shop container with ID: " + containerId);
    }

    public static void ensureJuiceShopIsRunning() {
        try (DockerClient dockerClient = createDockerClient()) {
            dockerClient.pullImageCmd(IMAGE_NAME).start().awaitCompletion();

            List<Container> containers = dockerClient.listContainersCmd()
                                                     .withShowAll(true)
                                                     .withNameFilter(List.of(CONTAINER_NAME))
                                                     .exec();
            if (containers.isEmpty()) {
                createAndStartContainer(dockerClient);
            } else {
                containerId = containers.get(0).getId();
                if (!containers.get(0).getState().equalsIgnoreCase("running")) {
                    dockerClient.startContainerCmd(containerId).exec();
                    System.out.println("OWASP Juice Shop container was stopped. It's now started with ID: " + containerId);
                } else {
                    System.out.println("OWASP Juice Shop container is already running with ID: " + containerId);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopAndRemoveContainer() {
        try (DockerClient dockerClient = createDockerClient()) {
            if (containerId != null && !containerId.isEmpty()) {
                dockerClient.stopContainerCmd(containerId).exec();
                System.out.println("Stopped container with ID: " + containerId);

                dockerClient.removeContainerCmd(containerId).exec();
                System.out.println("Removed container with ID: " + containerId);
                containerId = null; // Reset the container ID after removal
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isDockerRunning() {
        ProcessBuilder processBuilder = new ProcessBuilder();
        boolean isRunning = false;

        try {
            // For Windows
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                processBuilder.command("cmd.exe", "/c", "docker", "version");
            } else {
                // For Unix-based systems
                processBuilder.command("sh", "-c", "docker version");
            }

            Process process = processBuilder.start();

            // Wait for the process to exit and check the exit value
            int exitVal = process.waitFor();
            isRunning = (exitVal == 0); // If the exit value is 0, Docker is running

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt(); // Handle interrupted exception
        }

        return isRunning;
    }

}