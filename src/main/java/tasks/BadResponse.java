package tasks;

public class BadResponse extends RuntimeException {
    public BadResponse(String extra) {
        super("FAILED: " + extra);
    }
}
