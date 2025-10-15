package Exception;

public class WordNotInAcceptedListException extends RuntimeException {
    public WordNotInAcceptedListException(String message) {
        super(message);
    }
}
