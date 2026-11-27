package exception;

// Thrown when an unregistered or suspended team is assigned to a fixture
public class UnregisteredTeamException extends KPFLException {
    private static final long serialVersionUID = 1L;

    public UnregisteredTeamException(String message) {
        super(message);
    }
}
