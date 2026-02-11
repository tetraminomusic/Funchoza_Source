package settings;

import footbolchik.WholeGame;

public class SetupStatGame {

    private WholeGame game;
    private GameSettingsManager settingsManager;

    public SetupStatGame(WholeGame game, GameSettingsManager settingsManager) {
        this.game = game;
        this.settingsManager = settingsManager;
    }

    public void setupGame() {
        GameSettings settings = settingsManager.getSettings();
        settings.applyToGame(game);
        System.out.println("Ну крч тут стата, малоли ты забыл если чё");
        System.out.println("Креветки: " + settings.shrimpCount());
        System.out.println("Акулы: " + settings.sharkCount());
        System.out.println("Скорость: " + settings.gameSpeed() + "мс");
        System.out.println("Цель: " + settings.scoreTarget() + " очков");
        System.out.println("Поле: " + settings.fieldWidth() + "x" + settings.fieldHeight());
        System.out.println();
    }
}
