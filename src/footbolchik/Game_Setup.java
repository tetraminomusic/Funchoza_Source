package footbolchik;
import message.GameMessage;
import mrazi.*;

public class Game_Setup {
    private Field field;

    public Game_Setup(Field field) {
        this.field = field;
    }

    public void ResetRound() {
        GameMessage.START_ROUND.print();
        for (Player p : field.getTeamPlayers()) {
            p.moveRandomly(SpawnWidth(), SpawnHeight());
            p.setHasBall(false);
        }
        for (Shark s : field.getSharks()) {
            s.moveRandomly(SpawnWidth(), SpawnHeight());
        }
        RandomBallSetting(field);
        System.out.println(GameMessage.BALL_AGAIN.getMessage() + field.getPlayerWithBall().getName() + ".");
        System.out.println(GameMessage.SCORE_MESSAGE_SHRIMP_START.getMessage() + field.getTeamScore() + GameMessage.SCORE_MESSAGE_SHARK_END.getMessage() + field.getSharkScore());
        GameMessage.DIVIDER_LINE.print();
    }

    private int SpawnWidth() {
        return field.random.nextInt(Math.max(1, field.getFieldWidth()));
    }

    public int SpawnHeight() {
        return field.random.nextInt(Math.max(1, field.getFieldHeight()));
    }

    protected static void RandomBallSetting(Field field) {
        field.setPlayerWithBall(field.teamPlayers.get(field.random.nextInt(field.teamPlayers.size())));
    }

    public void initializeGame(int numShrimps, int numSharks) {
        field.teamPlayers.clear();
        field.sharks.clear();
        field.setTeamScore(0);
        field.setSharkScore(0);
        field.setGameTime(0);

        field.snail = new Snail(SpawnWidth(), SpawnHeight());
        field.teamPlayers.add(field.snail);

        for (int i = 0; i < numShrimps - 1; i++) {
            field.teamPlayers.add(new Shrimp(SpawnWidth(), SpawnHeight()));
        }

        for (int i = 0; i < numSharks; i++) {
            field.sharks.add(new Shark(SpawnWidth(), SpawnHeight()));
        }

        RandomBallSetting(field);
        System.out.println(GameMessage.GAME_START.getMessage() + field.playerWithBall.getName() + ".");
        GameMessage.DIVIDER_LINE.print();
    }

}