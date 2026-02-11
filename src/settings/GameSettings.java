package settings;

import footbolchik.WholeGame;
import message.GameSettingMessage;

public record GameSettings(
        int shrimpCount,
        int sharkCount,
        long gameSpeed,
        int scoreTarget,
        int fieldWidth,
        int fieldHeight
) {
    public GameSettings {
        // Валидация параметров
        if (shrimpCount < 1 || shrimpCount > 20) {
            throw new IllegalArgumentException(GameSettingMessage.ILLEGAL_SHRIMP_NUM.getMessage());
        }
        if (sharkCount < 1 || sharkCount > 10) {
            throw new IllegalArgumentException(GameSettingMessage.ILLEGAL_SHARK_NUM.getMessage());
        }
        if (gameSpeed < 500 || gameSpeed > 5000) {
            throw new IllegalArgumentException(GameSettingMessage.ILLEGAL_GAME_SPEED.getMessage());
        }
        if (scoreTarget < 1 || scoreTarget > 20) {
            throw new IllegalArgumentException(GameSettingMessage.ILLEGAL_GAME_SCORE.getMessage());
        }
        if (fieldWidth < 10 || fieldWidth > 50 || fieldHeight < 8 || fieldHeight > 30) {
            throw new IllegalArgumentException(GameSettingMessage.ILLEGAL_FIELD_SIZE.getMessage());
        }
    }
    public static GameSettings defaults() {
        return new GameSettings(8, 3, 3000, 5, 15, 10);
    }

    public void applyToGame(WholeGame game) {
        game.setShrimpNumber(shrimpCount);
        game.setSharkNumber(sharkCount);
        game.setGameSpeed(gameSpeed);
        game.setScoreRang(scoreTarget);
        game.setFieldSize(fieldWidth, fieldHeight);
    }
}
