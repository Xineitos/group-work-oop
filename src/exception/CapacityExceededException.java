package exception;

// Thrown when ticket sales would exceed the stadium's seating capacity
public class CapacityExceededException extends KPFLException {
    private static final long serialVersionUID = 1L;

    public CapacityExceededException(String message) {
        super(message);
    }
}
