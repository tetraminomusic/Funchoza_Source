package menu_ui;

import footbolchik.WholeGame;
import message.GameResult;
import muzlo_vidosi.*;
import settings.GameSettingsManager;
import settings.SetupStatGame;

import java.util.Scanner;

import static asciiPictures.GameMenuPictures.*;
import static interfaces.ClearConsoleSpace.clearConsole;
import static interfaces.KeyPressingContinue.pressAnyKeyToContinue;

public class GameMenu {
    private Scanner scanner;
    private WholeGame game;
    private GameSettingsManager settingsManager;
    private Music background_menu = new Music(RandomTrack.getRandomMenuTrack(),true);
    private Music bayan = new Music(RandomTrack.getRandomSettingsTrack(), true);
    private Music game_sound = new Music(RandomTrack.getRandomGameTrack(), true);

    public GameMenu() {
        this.scanner = new Scanner(System.in);
        this.game = new WholeGame();
        this.settingsManager = new GameSettingsManager(scanner);
    }

    public void showMenu() {
        while (true) {
            GameResultsManager.stopAllMusic();
            game_sound.stopSound();
            bayan.stopSound();
            background_menu.stopSound();
            background_menu.playSound();
            clearConsole();
            printFunchozaTxt();
            printMenuButtons();
            int choice = getMenuChoice();
            handleChoice(choice);
        }
    }
    private int getMenuChoice() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                if (choice == 1488 || (choice >= 1 && choice <= 5)) {
                    return choice;
                } else {
                    System.out.print("Пожалуйста, введите число от 1 до 5: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Неверный ввод. Введите число от 1 до 5: ");
            }
        }
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                showIntroVideo();
                break;
            case 2:
                startGame();
                break;
            case 3:
                showSettings();
                break;
            case 4:
                showTitles();
                break;
            case 5:
                exitGame();
                break;
            case 1488:
                secretMenu();
                break;
        }
    }

    private void secretMenu() {
        background_menu.stopSound();
        PolyakovMenu polyakovMenu = new PolyakovMenu(scanner);
        polyakovMenu.secretMenu();
    }
    private void showTitles() {
        clearConsole();
        background_menu.stopSound();
        VideoPlayer.playVideo("cutsceni_ot_kodzimi/titles.mp4");
        pressAnyKeyToContinue(scanner);
    }
    private void showIntroVideo() {
        background_menu.stopSound();
        clearConsole();
        System.out.println("Запуск вступительного видео...");
        VideoPlayer.playVideo("cutsceni_ot_kodzimi/intro.mp4");
        pressAnyKeyToContinue(scanner);
    }

    private void startGame() {
        clearConsole();
        LoadingScreen.showLoadingScreen("creative", 10000);
        background_menu.stopSound();
        game_sound.playSound();

        SetupStatGame setupStatGame = new SetupStatGame(game, settingsManager);
        setupStatGame.setupGame();

        GameResult result = game.run();
        showResults(result);
    }

    private void showResults(GameResult result) {
        game_sound.stopSound();
        GameResultsManager gameResultsManager = new GameResultsManager();
        gameResultsManager.showGameResults(game, result);
        pressAnyKeyToContinue(scanner);
        LoadingScreen.showLoadingScreen("default", 15000);
    }


    private void showSettings() {
        LoadingScreen.showLoadingScreen("default", 25000);
        clearConsole();
        game_sound.stopSound();
        background_menu.stopSound();
        bayan.playSound();
        settingsManager.showSettingsMenu();
        LoadingScreen.showLoadingScreen("default", 20000);
    }

    private void exitGame() {
        background_menu.stopSound();
        clearConsole();
        System.out.println("ну пока типа");
        System.exit(0);
    }
}