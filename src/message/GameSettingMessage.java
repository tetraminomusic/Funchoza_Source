package message;

public enum GameSettingMessage {
    ILLEGAL_SHRIMP_NUM("Креветок должно быть от 1 до 20"),
    ILLEGAL_SHARK_NUM("Акул должно быть от 1 до 10"),
    ILLEGAL_GAME_SPEED("Скорость должна быть от 500 до 5000 мс"),
    ILLEGAL_GAME_SCORE("Цель должна быть от 1 до 20 очков"),
    ILLEGAL_FIELD_SIZE("Поле должно быть от 10x8 до 50x30");

    private final String message;

    GameSettingMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void print() {
        System.out.println(this.message);
    }
}
