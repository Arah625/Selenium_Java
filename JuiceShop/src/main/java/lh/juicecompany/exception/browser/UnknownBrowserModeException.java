package lh.juicecompany.exception.browser;

/**
 * Thrown to indicate that an unsupported or unrecognized browser mode was specified. This runtime exception
 * is typically raised when attempting to initialize a web browser with a mode (e.g., incognito, headless)
 * that the system does not support or that was incorrectly specified.
 * <p>
 * This exception facilitates the identification and correction of browser mode configuration issues,
 * ensuring that only valid and supported browser modes are utilized during web driver initialization.
 */
public class UnknownBrowserModeException extends RuntimeException {

    /**
     * Constructs a new exception with the specified detail message. The message aims to
     * provide clarity on the error by specifying the unrecognized browser mode and may suggest
     * corrective actions or list supported modes.
     *
     * @param message The detail message explaining the issue and possibly suggesting how to resolve it.
     */
    public UnknownBrowserModeException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception with the specified detail message and a cause. This constructor
     * allows for the association of a deeper cause with the exception, providing additional context
     * or pointing to the underlying issue that resulted in the exception being thrown.
     *
     * @param message The detail message explaining the issue.
     * @param cause   The cause of the exception, which offers insight into the root problem or
     *                the sequence of events leading to the exception.
     */
    public UnknownBrowserModeException(String message, Throwable cause) {
        super(message, cause);
    }
}