package exceptions.TicketException;

public class TicketExistException extends RuntimeException {
    public TicketExistException(String message) {
        super(message);
    }
}
