package models.exceptions;

public class WorkshopException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public WorkshopException(String msg) {
        super(msg);
    }
}
