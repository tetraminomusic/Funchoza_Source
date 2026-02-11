import menu_ui.GameMenu;
import menu_ui.StartupAnimation;

public class Main {
    public static void main(String[] args) {
        try {
            StartupAnimation startupAnimation = new StartupAnimation();
            startupAnimation.showStartupAnimation();
            GameMenu menu = new GameMenu();
            menu.showMenu();

        } catch (Exception e) {
            System.err.println("мистейк, емае: " + e.getMessage());
            e.printStackTrace();
        }

    }
}