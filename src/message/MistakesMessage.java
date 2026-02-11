package message;

public enum MistakesMessage {

    COUNT_SHRIMP_ZERO("Ну ты оползень, реально, как ты себе представляешь отрицательное количество креветок"),
    COUNT_SHRIMP_OVER("Ну ты перебарщиваешь с количеством креветок, харэ"),

    COUNT_SHARK_ZERO("Ну ты оползень, реально, как ты себе представляешь отрицательное количество акул"),
    COUNT_SHARK_OVER("У меня игра не оптимизирована под такой баттл рояль, угомонись, реально"),

    COUNT_SPEED_ZERO("Брат, нельзя отрицательные числа в скорость писать, брат"),
    COUNT_SPEED_OVER( "У меня игра не оптимизированна никак, ты хочешь смерти своему компу?"),

    COUNT_SCORE_ZERO("Ты шаполопай, ты реально дурак?"),
    COUNT_SCORE_OVER("Ну ты и зачем им столько в футбик гонять, неуч"),

    COUNT_FIELD_ZERO("Шляпа: значения поля меньше 0"),
    COUNT_FIELD_OVER("Шляпа: перебор, брат"),

    FIELD_FAIL_SET("Игровое поле должно быть инициализировано перед запуском игры"),
    FIELD_FAIL_WIDTH("Ширина поля не установлено. Сначала вызовите SetFieldSize()"),
    FIELD_FAIL_SHARK_GET("Количество акул не установлено. Сначала вызовите setShrimpNumber()"),
    FIELD_FAIL_SHRIMP_GET("Количество креветок не установлено. Сначала вызовите SetShrimpNumber()"),

    MUSIC_FAIL_FILE_NAME("Брат, выбери уже норм трек для воспроизведения");

    private final String message;

    MistakesMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void print() {
        System.out.println(this.message);
    }

}
