package message;

public enum GameMessage {
    GAME_START("Игра началась! Мяч у "),
    START_ROUND("\n--- Новый раунд начинается! ---"),
    DIVIDER_LINE("------------------------------------"),

    TURN_MESSAGE_START("\n--- Ход "),
    TURN_MESSAGE_END(" ---"),

    SCORE_MESSAGE_START(" Счет: "),
    SCORE_MESSAGE_SHRIMP_START("Счет: Креветки "),
    SCORE_MESSAGE_SHARK_END(" - Акулы "),

    FUNCHOZA_WITH_BALL_WAS_EATEN("ИГРА ОКОНЧЕНА! " + "Фунчозу с мячом схавали, бро, ты абсолютно поломал мой шедевро-сюжет \uD83D\uDC80\uD83D\uDC80\uD83D\uDC80"),
    FUNCHOZA_WAS_EATEN("ИГРА ОКОНЧЕНА! " + "Фунчозу схавали, бро, ты поломал мой шедевро-сюжет \uD83D\uDC80\uD83D\uDC80\uD83D\uDC80"),
    FUNCHOZA_OR(" использует метод 'Ор выше гор' и поднимает уверенность всей команды!"),

    SHRIMP_WINNER("ПОБЕДА КОМАНДЫ КРЕВЕТОК И УЛИТКИ!"),

    GAME_WAS_STOPPED("Игра прервана."),
    GAME_WAS_ENDED("ИГРА ОКОНЧЕНА! "),
    WAS_EATEN(" был съеден с мячом"),

    SHARK_WINNER("ПОБЕДА КОМАНДЫ АКУЛ!"),
    SHARK_BALL_OUT_OF_BOUNDS("Мяч улетел далеко мимо ворот. Команда акул проиграла раунд."),
    SHARK_BALL_SHTANGA("Мяч попал в штангу! Мяч отлетает к случайному игроку команды."),
    SHARK_PERFECT_HIT(" ЗАБИВАЕТ ГОЛ УДАРОМ ПЛАВНИКОМ!"),
    SHARK_TRY_HIT(" использует удар плавником по мячу!"),

    NO_WAY_FOR_PASS(" не смог найти никого для паса. Перемещение..."),

    ALL_TEAM_WAS_EATEN("Вся команда съедена! ИГРА ОКОНЧЕНА!"),

    BALL_AGAIN("Мяч снова у "),
    BALL_COLLECTED("Мяч подхватил "),
    BALL_LOST("Мяч потерян, передаем его случайному игроку...");

    private final String message;

    GameMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void print() {
        System.out.println(this.message);
    }

}
