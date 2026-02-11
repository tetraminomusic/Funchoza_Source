package muzlo_vidosi;

import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class RandomTrack {

    private static final Random random = new Random();

    private static final List<String> MENU = Arrays.asList(
            "Sneaky_Snitch.mp3",
            "Investigations.mp3",
            "Meatball_Parade.mp3",
            "Main_Menu.mp3",
            "Clash_Royal.mp3",
            "Fade.mp3"
    );

    private static final List<String> IN_GAME = Arrays.asList(
            "trap.mp3",
            "Shark_Theme.mp3",
            "Barsa.mp3",
            "Tima_Rakov.mp3",
            "luntic.mp3"
    );

    private static final List<String> SETTINGS = Arrays.asList(
            "Деревня дураков.mp3",
            "Bayan.mp3",
            "Kevin MacLeod - Carefree.mp3",
            "Sni Sobaki.mp3"
    );

    private static final List<String> EATEN = Arrays.asList(
            "eaten.mp3",
            "eaten2.mp3",
            "am-am-am.mp3"
    );

    private static final List<String> MOVE = Arrays.asList(
            "running.mp3",
            "running2.mp3",
            "walking.mp3"
    );

    public static String getRandomMove() {
        return MOVE.get((random.nextInt(MOVE.size())));
    }

    public static String getRandomEaten() {
        return EATEN.get(random.nextInt(EATEN.size()));
    }

    public static String getRandomGameTrack() {
        return IN_GAME.get(random.nextInt(IN_GAME.size()));
    }

    public static String getRandomMenuTrack() {
        return MENU.get(random.nextInt(MENU.size()));
    }

    public static String getRandomSettingsTrack() {
        return SETTINGS.get(random.nextInt(SETTINGS.size()));
    }


}