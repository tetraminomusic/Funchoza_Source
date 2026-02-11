package interfaces;
import muzlo_vidosi.Music;
import muzlo_vidosi.RandomTrack;

import java.util.Random;

public interface RandomMove {
    Random random = new Random();
    default void moveRandomly(int fieldWidth, int fieldHeight) {
        Random random2 = new Random();
        if (random2.nextDouble() <= 0.2) {
            Music move_sound = new Music(RandomTrack.getRandomMove(), false);
            move_sound.playSound();
        }
        int safeWidth = Math.max(1, fieldWidth);
        int safeHeight = Math.max(1, fieldHeight);
        int x = random.nextInt(safeWidth);
        int y = random.nextInt(safeHeight);
    }
}
