package menu_ui;

import footbolchik.WholeGame;
import interfaces.ClearConsoleSpace;
import message.GameResult;
import muzlo_vidosi.Music;

public class GameResultsManager {
    private static Music win_background = new Music("win.mp3", true);
    private static Music lose_background = new Music("lose.mp3", true);
    private static Music lox = new Music("lox.mp3", false);

    public void showGameResults(WholeGame game, GameResult result) {
        ClearConsoleSpace.clearConsole();
        System.out.println("══════════════════════════════════");
        System.out.println("           РЕЗУЛЬТАТЫ ИГРЫ       ");
        System.out.println("══════════════════════════════════");
        System.out.println();

        switch (result) {
            case SHRIMP_TEAM_WON:
                win_background.playSound();
                System.out.println("GOIDA ZOV");
                System.out.println("Мы выиграли крч");
                break;

            case SHARK_TEAM_WON:
                lose_background.playSound();
                System.out.println(" ПОБЕДА АКУЛ!");
                System.out.println("Акулы празднуют свою победу!");
                break;

            case ALL_TEAM_EATEN:
                lose_background.playSound();
                System.out.println("💀 ВСЯ КОМАНДА СЪЕДЕНА! 💀");
                System.out.println("Нас схавали");
                break;

            case FUNCHOZA_EATEN:
                lox.playSound();
                lose_background.playSound();
                System.out.println("ФУНЧОЗУ СЪЕЛИ!");
                System.out.println("Шедевро-сюжет сломан");
                break;

            case FUNCHOZA_WITH_BALL_EATEN:
                lox.playSound();
                lose_background.playSound();
                System.out.println("ФУНЧОЗУ С МЯЧОМ СЪЕЛИ!");
                System.out.println("Удаляй игру, нуб");
                break;

            case PLAYER_WITH_BALL_EATEN:
                lox.playSound();
                lose_background.playSound();
                System.out.println("ИГРОК С МЯЧОМ СЪЕДЕН!");
                System.out.println("Епстудей");
                break;

            case CONTINUE:
                System.out.println("Игра была прервана");
                System.out.println("Возвращайтесь чтобы продолжить!");
                break;
        }

        System.out.println();
        System.out.println("ФИНАЛЬНЫЙ СЧЕТ:");
        System.out.println("Креветки: " + game.getTeamScore() + " - Акулы: " + game.getSharkScore());
        System.out.println();

        showAdditionalStats(game, result);
    }

    private void showAdditionalStats(WholeGame game, GameResult result) {
        System.out.println("СТАТИСТИКА:");
        switch (result) {
            case SHRIMP_TEAM_WON:
                System.out.println("Креветки чисто пацаны ваще ребята");
                break;
            case SHARK_TEAM_WON:
                System.out.println("Тi лох");
                break;
            case ALL_TEAM_EATEN:
                System.out.println("Всю тиму схавали");
                break;
            case FUNCHOZA_EATEN:
            case FUNCHOZA_WITH_BALL_EATEN:
                System.out.println("Минус сюжет");
                break;
        }

        System.out.println("Сыграно ходов: " + game.getGameTime());
    }

    public static void stopAllMusic() {
        win_background.stopSound();
        lose_background.stopSound();
        lox.stopSound();
    }
}