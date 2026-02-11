package oshibki.setup;

public class IncorrectFileNameException extends Exception {
    public IncorrectFileNameException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Ошибка загрузки файла: " + super.getMessage() +
                (getCause() != null ? ". Причина тряски: " + getCause().getMessage() : "");
    }
}