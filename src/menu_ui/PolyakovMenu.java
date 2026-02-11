package menu_ui;

import interfaces.TestGameMode;
import muzlo_vidosi.Music;
import java.util.Scanner;

import static asciiPictures.GameMenuPictures.printPolyakovTxt;
import static interfaces.ClearConsoleSpace.clearConsole;
import static muzlo_vidosi.ImageOpener.openImage;

public class PolyakovMenu {
    Scanner scanner;
    private static boolean isTest = false;
    private int i = 0;
    Music background = new Music("terminal_track.mp3",true);

    public PolyakovMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void secretMenu() {
        clearConsole();
        background.playSound();
        System.out.println("Вы попали в меню отладки, здесь стаит дистрибутив линукс ХуUnix. Доступные команды: run, ls");
        linuxTerminalEmulator();
    }

    public static void polyakovTestMode(boolean bebra) {
        isTest = bebra;
    }

    private void linuxTerminalEmulator() {
        String command;
        boolean exitTerminal = false;

        do {
            System.out.print("krevetkakruto@debug-terminal:~$ ");

            command = scanner.nextLine().trim();
            if (command.equals("ls")) {
                System.out.println("polyakov.exe");
            } else if (command.equals("run")) {
                    System.out.println("run: запускает исполняемые файлы");
            } else if (command.equals("run polyakov.exe")) {
                executePolyakovExe();
            }else if (command.equals("test")) {
                TestGameMode.run();
                System.out.println("Режим тестирования включён");
            }else if (command.equals("exit")) {
                background.stopSound();
                exitTerminal = true;
            } else if (!command.isEmpty()) {
                System.out.println("bash: " + command + ": команда не найдена");
            }

        } while (!exitTerminal);
    }

    private void executePolyakovExe() {
        i = 0;
        System.out.println("Запуск polyakov.exe...");
        System.out.println("Инициализация системы...");
        try {
            for (int i = 0; i < 3; i++) {
                System.out.print(".");
                Thread.sleep(500);
            }
            System.out.println();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        background.stopSound();
        while (true) {
            i++;
            Music screem = new Music("screem.mp3",false);
            screem.playSound();
            printPolyakovTxt();
            openImage("polyakov.jpg");
            if (isTest && i == 2) {return;}
        }
    }
}
