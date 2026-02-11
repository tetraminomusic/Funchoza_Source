package oshibki.setup;

public class GameConfigurationException extends RuntimeException {
    public GameConfigurationException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Ошибка конфигурации игры: " + super.getMessage() +
                (getCause() != null ? ". Причина тряски: " + getCause().getMessage() : "");
    }
}