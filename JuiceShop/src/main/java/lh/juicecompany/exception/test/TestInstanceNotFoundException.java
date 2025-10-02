package lh.juicecompany.exception.test;

/**
 * Indicates that a required test instance could not be located. This exception is thrown in
 * scenarios where the test environment or framework expects certain test instances to be present
 * and correctly initialized, but fails to find them, possibly due to misconfiguration, incorrect
 * setup, or other issues in the test infrastructure.
 * <p>
 * Extending {@link IllegalStateException}, this exception serves as a clear indicator of problems
 * within the test setup that require immediate attention to ensure the integrity and reliability
 * of the testing process.
 */
public class TestInstanceNotFoundException extends IllegalStateException {

    /**
     * Constructs a new exception with the specified detail message. The message provides
     * insights into the nature of the failure, typically indicating which test instance was
     * expected but could not be found, thereby assisting in the diagnosis and resolution of
     * test setup issues.
     *
     * @param message The detail message explaining the absence of the required test instance.
     */
    //TODO: Why it's not used?
    public TestInstanceNotFoundException(String message) {
        super(message);
    }
}