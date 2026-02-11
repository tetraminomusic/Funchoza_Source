package interfaces;

import menu_ui.LoadingScreen;
import menu_ui.PolyakovMenu;
import menu_ui.StartupAnimation;

public interface TestGameMode {

    static void run() {
        LoadingScreen.startLoadingScreen(false);
        StartupAnimation.isStartIntro(false);
        PolyakovMenu.polyakovTestMode(true);
    }
}
