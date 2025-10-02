package lh.juicecompany.exception;

/**
 * Thrown to indicate that an error has occurred due to improper pairing or matching of arguments.
 * This exception is typically raised in scenarios where methods or configurations require arguments
 * to be provided in pairs or sets that match certain criteria, but the provided arguments do not
 * satisfy these requirements.
 * <p>
 * Extending {@link IllegalArgumentException}, this exception aids in quickly identifying and
 * addressing issues related to argument pairing, ensuring that methods or configurations are
 * correctly utilized with the appropriate sets of arguments.
 */
public class PairingArgumentsException extends IllegalArgumentException {

    /**
     * Constructs a new exception with the specified detail message. The message aims to
     * provide clarity on the specific pairing or matching issue encountered, offering insights
     * into how the arguments were expected to be paired or matched and the nature of the mismatch.
     *
     * @param message The detail message explaining the issue with argument pairing or matching.
     */
    //TODO: Why it's not used?
    public PairingArgumentsException(String message) {
        super(message);
    }
}