public class VectorEmptyException extends RuntimeException {

    public VectorEmptyException() {
        super();
    }

    public VectorEmptyException(String message) {
        super(message);
    }

    public VectorEmptyException(String message, Throwable cause) {
        super(message, cause);
    }
}