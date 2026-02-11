package mrazi;

import message.GameMessage;
import muzlo_vidosi.Music;

public class Shark extends Game_object {
    private static int sharkCounter = 0;
    private String name;
    private Music shtanga = new Music("shtanga.mp3", false);
    private Music mimo = new Music("string.mp3", false);

    public Shark(int x, int y) {
        super(x, y);
        this.name = "Акула " + (++sharkCounter);
    }

    public String getName() {
        return name;
    }

    public boolean attackPlayer(Player player, double eatChance) {
        if (getDistanceTo(player) < 3) {
            if (random.nextDouble() < eatChance) {
                System.out.println(this.name + " съела " + player.getName() + "!");
                return true;
            }
        }
        return false;
    }

    public boolean finHit(Player playerWithBall, int goalX, int goalY) {
        if (getDistanceTo(playerWithBall) < 4) {
            System.out.println(this.name + GameMessage.SHARK_TRY_HIT.getMessage());
            double distanceToGoal = getDistanceTo(new Game_object(goalX, goalY) {});
            double distanceCoefficient = 3.0 - (distanceToGoal / 10.0);
            if (distanceCoefficient < 1.0) distanceCoefficient = 1.0;

            double shotChance = 0.15 * distanceCoefficient;
            if (shotChance > 0.6) shotChance = 0.6;

            double roll = random.nextDouble();

            if (roll < shotChance) {
                System.out.println(this.name + GameMessage.SHARK_PERFECT_HIT.getMessage());
                return true;
            } else if (roll < shotChance + 0.3) {
                GameMessage.SHARK_BALL_OUT_OF_BOUNDS.print();
                mimo.playSound();
                return false;
            } else {
                GameMessage.SHARK_BALL_SHTANGA.print();
                shtanga.playSound();
                return false;
            }
        }
        return false;
    }
}