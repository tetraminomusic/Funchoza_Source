package muzlo_vidosi;

import java.io.IOException;

public class ImageOpener {

    public static void openImage(String name) {
        try {
            String imagePath = "topsecret/" + name;

            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                Runtime.getRuntime().exec(new String[]{"cmd", "/c", "start", imagePath});
            }
            else if (System.getProperty("os.name").toLowerCase().contains("mac")) {
                Runtime.getRuntime().exec(new String[]{"open", imagePath});
            }
            else {
                Runtime.getRuntime().exec(new String[]{"xdg-open", imagePath});
            }

        } catch (IOException e) {
            System.out.println("Ошибка при открытии изображения: " + e.getMessage());
        }
    }
}
