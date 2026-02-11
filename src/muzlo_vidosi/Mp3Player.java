package muzlo_vidosi;

import javazoom.jl.player.Player;
import java.io.InputStream;

public class Mp3Player {
    private Player player;
    private String audioPath;
    private boolean isLooping;
    private Thread playerThread;
    private volatile boolean stopRequested = false;

    public Mp3Player(String audioPath, boolean loop) {
        this.audioPath = audioPath;
        this.isLooping = loop;
    }

    public void play() {
        stopRequested = false;
        playerThread = new Thread(() -> {
            try {
                do {
                    if (stopRequested) break;

                    InputStream audioStream = getAudioStream();
                    if (audioStream == null) break;

                    player = new Player(audioStream);

                    while (!stopRequested && !player.isComplete()) {
                        player.play(1);
                    }

                    try {
                        audioStream.close();
                    } catch (Exception e) {
                    }

                    if (player != null) {
                        player.close();
                        player = null;
                    }

                    if (stopRequested) break;

                    if (isLooping) {
                        Thread.sleep(50);
                    }

                } while (isLooping && !stopRequested);

            } catch (Exception e) {
                if (!stopRequested) {
                }
            }
        });

        playerThread.start();
    }

    private InputStream getAudioStream() {
        try {
            InputStream stream = getClass().getClassLoader().getResourceAsStream(audioPath);
            if (stream != null) {
                return stream;
            }

            // Пробуем с начальным /
            if (!audioPath.startsWith("/")) {
                stream = getClass().getClassLoader().getResourceAsStream("/" + audioPath);
                if (stream != null) {
                    return stream;
                }
            }

            // Пробуем как файл
            return new java.io.FileInputStream(audioPath);

        } catch (Exception e) {
            return null;
        }
    }

    public void close() {
        stopRequested = true;

        if (player != null) {
            player.close();
            player = null;
        }

        if (playerThread != null && playerThread.isAlive()) {
            playerThread.interrupt();
            try {
                playerThread.join(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}