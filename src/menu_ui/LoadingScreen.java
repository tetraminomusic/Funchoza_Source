package menu_ui;

import interfaces.ClearConsoleSpace;
import asciiPictures.LoadingScreenPictures;

import static asciiPictures.LoadingScreenPictures.CREATIVE_LOADING;
import static asciiPictures.LoadingScreenPictures.LOADING_FRAMES;

public class LoadingScreen implements ClearConsoleSpace {
    static boolean isShows = true;

    public static void startLoadingScreen(boolean bebra) {
        isShows = bebra;
    }

    public static void showLoadingScreen(String type, int durationMs) {
        if (isShows == false) {return;}
        ClearConsoleSpace.clearConsole();

        switch (type.toLowerCase()) {
            case "creative":
                showCreativeLoading(CREATIVE_LOADING, durationMs);
                break;
            default:
                showProgressLoading(LOADING_FRAMES, durationMs);
                break;
        }
        ClearConsoleSpace.clearConsole();
    }

    private static void showProgressLoading(String[] frames, int totalDuration) {
        int frameDuration = totalDuration / frames.length;

        for (String frame : frames) {
            ClearConsoleSpace.clearConsole();
            System.out.println(LoadingScreenPictures.getLobster());
            System.out.println("\t\t\t\t\t\t\t" + LoadingScreenPictures.getCoachTips() + "\n\n\n");
            System.out.println(frame);
            sleep(frameDuration);
        }
    }

    private static void showCreativeLoading(String[] frames, int totalDuration) {
        int frameDuration = totalDuration / frames.length;
        for (int i = 0; i < frames.length; i++) {
            ClearConsoleSpace.clearConsole();
            String frame = frames[i];
            if (i == frames.length - 1) {
                frame = frame.replace("████████████████████", "███████████████████ 100%");
            } else {
                int progress = (i + 1) * 100 / frames.length;
                String progressBar = "█".repeat((i + 1) * 20 / frames.length) +
                        "░".repeat(20 - (i + 1) * 20 / frames.length);
                frame = frame.replace("▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓▓", progressBar);
            }
            System.out.println(frame);
            sleep(frameDuration);
        }
    }
    private static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}