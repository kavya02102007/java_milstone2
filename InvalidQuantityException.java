/**
 * Thrown when a delivery quantity is zero or negative.
 */
public class InvalidQuantityException extends Exception {
    private final int lineNumber;

    public InvalidQuantityException(int lineNumber, int quantity) {
        super("Invalid quantity " + quantity + " (must be greater than 0)");
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}
