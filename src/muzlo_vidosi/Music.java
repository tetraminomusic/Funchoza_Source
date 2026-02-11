package muzlo_vidosi;

import oshibki.setup.IncorrectFileNameException;
import message.MistakesMessage;
import java.io.File;
import java.io.InputStream;

public class Music {
    private Mp3Player mp3Player;
    private String nameFile;
    private boolean loop;

    public Music(String nameFile, boolean loop) {
        this.nameFile = nameFile;
        this.loop = loop;
    }

    public void playSound() {
        String audioPath = "sharmanka/" + nameFile;

        try {
            if (isResourceAvailable(audioPath)) {
                playAudio(audioPath);
                return;
            }

            File audioFile = new File(audioPath);
            if (audioFile.exists()) {
                playAudio(audioPath);
                return;
            }

            throw new IncorrectFileNameException(MistakesMessage.MUSIC_FAIL_FILE_NAME.getMessage());

        } catch (IncorrectFileNameException e) {
            playDefaultAudio();
        } catch (Exception e) {
            playDefaultAudio();
        }
    }

    private boolean isResourceAvailable(String path) {
        try {
            InputStream stream = getClass().getClassLoader().getResourceAsStream(path);
            if (stream != null) {
                stream.close();
                return true;
            }
            stream = getClass().getClassLoader().getResourceAsStream("/" + path);
            if (stream != null) {
                stream.close();
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    private void playAudio(String path) {
        stopSound();
        mp3Player = new Mp3Player(path, loop);
        mp3Player.play();
    }

    private void playDefaultAudio() {
        String defaultPath = "sharmanka/Kevin MacLeod - Carefree.mp3";
        stopSound();
        mp3Player = new Mp3Player(defaultPath, loop);
        mp3Player.play();
    }

    public void stopSound() {
        if (mp3Player != null) {
            mp3Player.close();
            mp3Player = null;
        }
    }
}