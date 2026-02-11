package settings;

import asciiPictures.GameMenuPictures;
import java.util.Scanner;

import static interfaces.ClearConsoleSpace.clearConsole;
import static interfaces.KeyPressingContinue.pressAnyKeyToContinue;

public class GameSettingsManager {
    private GameSettings settings;
    private Scanner scanner;

    public GameSettingsManager(Scanner scanner) {
        this.settings = GameSettings.defaults(); // Используем статический метод
        this.scanner = scanner;
    }

    public GameSettings getSettings() {
        return settings;
    }

    public void updateSettings(GameSettings newSettings) {
        this.settings = newSettings;
    }

    public void showSettingsMenu() {
        while (true) {
            clearConsole();
            GameMenuPictures.printSettingsTxt();
            System.out.println("══════════════════════════════════");
            System.out.println("          На стройке              ");
            System.out.println("══════════════════════════════════");
            // ИСПРАВЛЕНИЕ: используем автоматические геттеры record
            System.out.println("1. Количество креветок: " + settings.shrimpCount());
            System.out.println("2. Количество акул: " + settings.sharkCount());
            System.out.println("3. Скорость игры: " + settings.gameSpeed() + "мс");
            System.out.println("4. Цель игры (очков): " + settings.scoreTarget());
            System.out.println("5. Размер поля: " + settings.fieldWidth() + "x" + settings.fieldHeight());
            System.out.println();
            System.out.println("0. Назад в главное меню");
            System.out.println("══════════════════════════════════");
            System.out.print("Выберите настройку для изменения: ");

            try {
                String input = scanner.nextLine().trim();
                if ("0".equals(input)) {
                    return;
                }

                int choice = Integer.parseInt(input);
                if (!handleSettingsChoice(choice)) {
                    break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод!");
                pressAnyKeyToContinue(scanner);
            }
        }
    }

    private boolean handleSettingsChoice(int choice) {
        switch (choice) {
            case 1:
                setShrimpCountInteractive();
                return true;
            case 2:
                setSharkCountInteractive();
                return true;
            case 3:
                setGameSpeedInteractive();
                return true;
            case 4:
                setScoreTargetInteractive();
                return true;
            case 5:
                setFieldSizeInteractive();
                return true;
            case 6:
                setMaxTurnsInteractive();
                return true;
            default:
                System.out.println("Надо от 1-5 ввести, дибил");
                pressAnyKeyToContinue(scanner);
                return true;
        }
    }

    private void setShrimpCountInteractive() {
        System.out.print("Введите количество креветок (1-20): ");
        try {
            int count = Integer.parseInt(scanner.nextLine());

            // Создаем новый record с обновленным значением
            settings = new GameSettings(
                    count,                      // новое значение креветок
                    settings.sharkCount(),      // остальные без изменений
                    settings.gameSpeed(),
                    settings.scoreTarget(),
                    settings.fieldWidth(),
                    settings.fieldHeight()
            );

            System.out.println("Количество креветок установлено: " + count);
        } catch (NumberFormatException e) {
            System.out.println("Надо число ввести, дибил");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        pressAnyKeyToContinue(scanner);
    }


    private void setSharkCountInteractive() {
        System.out.print("Введите количество акул (1-10): ");
        try {
            int count = Integer.parseInt(scanner.nextLine());

            settings = new GameSettings(
                    settings.shrimpCount(),
                    count,                      // новое значение акул
                    settings.gameSpeed(),
                    settings.scoreTarget(),
                    settings.fieldWidth(),
                    settings.fieldHeight()
            );

            System.out.println("Количество акул установлено: " + count);
        } catch (NumberFormatException e) {
            System.out.println("Надо число ввести, дибил");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        pressAnyKeyToContinue(scanner);
    }

    private void setGameSpeedInteractive() {
        System.out.print("Введите скорость игры (мс, 500-5000): ");
        try {
            long speed = Long.parseLong(scanner.nextLine());

            settings = new GameSettings(
                    settings.shrimpCount(),
                    settings.sharkCount(),
                    speed,                      // новая скорость
                    settings.scoreTarget(),
                    settings.fieldWidth(),
                    settings.fieldHeight()
            );

            System.out.println("Скорость игры установлена: " + speed + "мс");
        } catch (NumberFormatException e) {
            System.out.println("Надо число ввести, дибил");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        pressAnyKeyToContinue(scanner);
    }

    private void setScoreTargetInteractive() {
        System.out.print("Введите цель игры (очков для победы, 1-20): ");
        try {
            int target = Integer.parseInt(scanner.nextLine());

            settings = new GameSettings(
                    settings.shrimpCount(),
                    settings.sharkCount(),
                    settings.gameSpeed(),
                    target,                     // новая цель
                    settings.fieldWidth(),
                    settings.fieldHeight()
            );

            System.out.println("Цель игры установлена: " + target + " очков");
        } catch (NumberFormatException e) {
            System.out.println("Надо число ввести, дибил");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        pressAnyKeyToContinue(scanner);
    }

    private void setFieldSizeInteractive() {
        System.out.print("Введите ширину поля (10-50): ");
        try {
            int width = Integer.parseInt(scanner.nextLine());
            System.out.print("Введите высоту поля (8-30): ");
            int height = Integer.parseInt(scanner.nextLine());

            settings = new GameSettings(
                    settings.shrimpCount(),
                    settings.sharkCount(),
                    settings.gameSpeed(),
                    settings.scoreTarget(),
                    width,
                    height
            );

            System.out.println("Размер поля установлен: " + width + "x" + height);
        } catch (NumberFormatException e) {
            System.out.println("Надо число ввести, дибил");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        pressAnyKeyToContinue(scanner);
    }

    private void setMaxTurnsInteractive() {
        System.out.print("Введите лимит ходов (10-100): ");
        try {
            int turns = Integer.parseInt(scanner.nextLine());

            settings = new GameSettings(
                    settings.shrimpCount(),
                    settings.sharkCount(),
                    settings.gameSpeed(),
                    settings.scoreTarget(),
                    settings.fieldWidth(),
                    settings.fieldHeight()
            );

            System.out.println("Лимит ходов установлен: " + turns);
        } catch (NumberFormatException e) {
            System.out.println("Надо число ввести, дибил");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        pressAnyKeyToContinue(scanner);
    }
}