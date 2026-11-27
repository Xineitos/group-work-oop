package exception;

// Thrown when a match score is a negative number
public class InvalidScoreException extends KPFLException {
    private static final long serialVersionUID = 1L;

    public InvalidScoreException(String message) {
        super(message);
    }
}
