package exception;

// Base exception for all KPFL business rule violations
public class KPFLException extends Exception {
    private static final long serialVersionUID = 1L;

    public KPFLException(String message) {
        super(message);
    }
}
