package message;

public enum GameResult {
    CONTINUE("Игра продолжается"),
    ALL_TEAM_EATEN("Вся команда съедена"),
    FUNCHOZA_EATEN("Фунчозу схавали"),
    FUNCHOZA_WITH_BALL_EATEN("Фунчозу с мячом схавали"),
    PLAYER_WITH_BALL_EATEN("Игрок с мячом съеден"),
    SHRIMP_TEAM_WON("Победа команды креветок"),
    SHARK_TEAM_WON("Победа команды акул");

    private final String description;

    GameResult(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
