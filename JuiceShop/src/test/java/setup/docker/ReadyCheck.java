package setup.docker;

import org.awaitility.Awaitility;
import org.awaitility.core.ConditionTimeoutException;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.concurrent.Callable;

public class ReadyCheck {

    public static boolean waitForApplicationUp(String url, Duration timeout, Duration pollingInterval) {
        Callable<Boolean> applicationIsUp = () -> getResponseCode(url) == HttpURLConnection.HTTP_OK;

        try {
            Awaitility.await().atMost(timeout)
                      .pollInterval(pollingInterval)
                      .until(applicationIsUp);
            return true; // Condition met within the timeout
        } catch (ConditionTimeoutException e) {
            System.err.println("The application did not come up within the specified timeout: " + timeout);
            return false;
        }
    }

    private static int getResponseCode(String urlString) {
        HttpURLConnection connection = null;
        try {
            URL url = URI.create(urlString).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            return connection.getResponseCode();
        } catch (MalformedURLException e) {
            System.err.println("The URL provided is malformed: " + urlString);
        } catch (IOException e) {
            System.err.println("Waiting for established connection to: " + urlString);
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        return -1; // Indicate failure to obtain response code
    }

}
