package htw.berlin.wi.prog2.service;

public class IllegalBurgerException extends RuntimeException {
    public IllegalBurgerException() {
        super();
    }

    public IllegalBurgerException(String message) {
        super(message);
    }

    public IllegalBurgerException(String message, Throwable cause) {
        super(message, cause);
    }

    public IllegalBurgerException(Throwable cause) {
        super(cause);
    }
}
