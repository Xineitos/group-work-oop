package exception;

// Thrown when a player does not meet the minimum age requirement
public class InvalidAgeException extends KPFLException {
    private static final long serialVersionUID = 1L;

    public InvalidAgeException(String message) {
        super(message);
    }
}
