package exception;

// Thrown when a customer's payment is less than the total amount due
public class InsufficientPaymentException extends KPFLException {
    private static final long serialVersionUID = 1L;

    public InsufficientPaymentException(String message) {
        super(message);
    }
}
