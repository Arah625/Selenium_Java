package lh.juicecompany.exception.browser;

/**
 * Indicates that an unsupported or unrecognized browser type was specified. This runtime exception
 * is thrown when the application encounters a browser specification that it cannot process, usually
 * due to a configuration or argument specifying a browser that is not included in the supported set.
 * <p>
 * This exception aids in quickly identifying and correcting issues related to browser configuration,
 * ensuring that only supported browser types are used.
 */
public class UnknownBrowserTypeException extends RuntimeException {

    /**
     * Constructs a new exception with the specified detail message. The message is intended to
     * provide a clear explanation of the error, typically specifying the unrecognized browser type
     * and suggesting corrective actions or listing supported types.
     *
     * @param message The detail message explaining the issue and possibly suggesting how to resolve it.
     */
    public UnknownBrowserTypeException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception with the specified detail message and a cause. This constructor is
     * useful for wrapping lower-level exceptions that may have led to the identification of the
     * unrecognized browser type, providing a more complete context for the error.
     *
     * @param message The detail message explaining the issue.
     * @param cause   The cause of the exception, which allows for tracing the exception to its source,
     *                providing deeper insight into the underlying problem.
     */
    public UnknownBrowserTypeException(String message, Throwable cause) {
        super(message, cause);
    }
}