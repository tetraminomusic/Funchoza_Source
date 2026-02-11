package menu_ui;

import asciiPictures.IntroHeadersPictures;
import muzlo_vidosi.Music;
import static interfaces.ClearConsoleSpace.clearConsole;

public class StartupAnimation {
    static boolean isShows = true;
    IntroHeadersPictures introHeaders = new IntroHeadersPictures();
    Music intro = new Music("unitaz.mp3", false);

    public static void isStartIntro(boolean bebra) {
        isShows = bebra;
    }

    public void showStartupAnimation() {
        if (isShows == false) {return;}
        try {
            intro.playSound();
            clearConsole();

            String[] logo = introHeaders.GetStudioHeader();

            for (String line : logo) {
                System.out.println(line);
                Thread.sleep(130);
            }

            Thread.sleep(2300);
            clearConsole();
            String Funchoza_Header = introHeaders.GetFunchozaHeader();
            System.out.println(Funchoza_Header);
            Thread.sleep(4000);
            clearConsole();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}