package mrazi;
import footbolchik.*;
import message.GameMessage;
import muzlo_vidosi.Music;

import java.util.List;

public class Snail extends Player {
    public Snail(int x, int y) {
        super(x, y, "Улитка Фунчоза");
        this.confidence = 1.5;

    }

    Music shout_sound = new Music("ahhh.mp3", false);

    private void shout(List<Player> teamPlayers) {
        if (random.nextDouble() < 0.35) {
            shout_sound.playSound();
            System.out.println(this.name + GameMessage.FUNCHOZA_OR.getMessage());

            for (Player p : teamPlayers) {
                p.increaseConfidence(0.5);
            }
        }
    }

    @Override
    public void moveRandomly(int fieldWidth, int fieldHeight) {
        super.moveRandomly(fieldWidth, fieldHeight);
        shout(Field.getInstance().getTeamPlayers());
    }
}