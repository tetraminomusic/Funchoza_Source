package footbolchik;

import java.util.Iterator;
import java.util.Random;

import message.GameMessage;
import message.GameResult;
import mrazi.*;
import muzlo_vidosi.Music;
import muzlo_vidosi.RandomTrack;

public class RunTurn {
    private Field field = Field.getInstance();
    private Random random;
    private int ScoreRang;
    private int maxTurns = 30; // Максимальное количество ходов
    private int currentTurn = 0; // Текущий ход
    private Music goal = new Music("goal_sound.mp3",false);
    private Music toys = new Music("toys.mp3", false);


    public RunTurn(Field field) {
        this.field = field;
        this.random = new Random();
    }

    public void resetTurns() {
        currentTurn = 0;
    }

    private String getScore() {
        return (GameMessage.SCORE_MESSAGE_START.getMessage() + field.getTeamScore() + " - " + field.getSharkScore());
    }

    public void setScoreRang(int ScoreRang) {
        this.ScoreRang = ScoreRang;
    }

    public GameResult playTurn() {
        currentTurn++;
        field.incrementGameTime();

        System.out.println("Ход: " + currentTurn + "/" + maxTurns);
        System.out.println(GameMessage.TURN_MESSAGE_START.getMessage() + field.getGameTime() + GameMessage.TURN_MESSAGE_END.getMessage());
        System.out.println(GameMessage.SCORE_MESSAGE_SHRIMP_START.getMessage() + field.getTeamScore() + GameMessage.SCORE_MESSAGE_SHARK_END.getMessage() + field.getSharkScore());


        if (currentTurn >= maxTurns) {
            try {
                return handleTimeLimitReached();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        Player currentPlayer = field.getPlayerWithBall();
        if (currentPlayer == null || !currentPlayer.hasBall()) {
            GameMessage.BALL_LOST.print();
            if (!field.getTeamPlayers().isEmpty()) {
                Game_Setup.RandomBallSetting(field);
                currentPlayer = field.getPlayerWithBall();
            } else {
                GameMessage.ALL_TEAM_WAS_EATEN.print();
                return GameResult.ALL_TEAM_EATEN;
            }
        }

        double currentPassRange = 5.0 + (field.getGameTime() / 8.0);
        double currentEatChance = 0.08 + (field.getGameTime() / 75.0);
        if (currentEatChance > 0.35) currentEatChance = 0.35;

        if (currentPlayer.pass(field.getTeamPlayers(), currentPassRange) == null) {
            currentPlayer.moveRandomly(field.getFieldWidth(), field.getFieldHeight());
        }

        // Гол наших слонов
        if (currentPlayer.hasBall() && currentPlayer.getDistanceTo(new Game_object(field.getGoalX(), field.getGoalY()) {}) < 7) {
            if (currentPlayer.shoot(field.getGoalX(), field.getGoalY())) {
                field.addTeamScore();
                goal.playSound();
                Game_Setup gameSetup = new Game_Setup(this.field);
                gameSetup.ResetRound();
                return GameResult.CONTINUE;
            }
        }

        // Действия акул
        Iterator<Player> playerIterator = field.getTeamPlayers().iterator();
        while (playerIterator.hasNext()) {
            Player player = playerIterator.next();
            for (Shark shark : field.getSharks()) {
                if (shark.attackPlayer(player, currentEatChance)) {
                    if (field.getTeamPlayers().isEmpty()) {
                        GameMessage.ALL_TEAM_WAS_EATEN.print();
                        return GameResult.ALL_TEAM_EATEN;
                    } else if (player instanceof Snail) {
                        if (player.hasBall()) {
                            GameMessage.FUNCHOZA_WITH_BALL_WAS_EATEN.print();
                            Music death = new Music(RandomTrack.getRandomEaten(), false);
                            death.playSound();
                            return GameResult.FUNCHOZA_WITH_BALL_EATEN;
                        } else {
                            GameMessage.FUNCHOZA_WAS_EATEN.print();
                            Music death = new Music(RandomTrack.getRandomEaten(), false);
                            death.playSound();
                            return GameResult.FUNCHOZA_EATEN;
                        }
                    } else if (player.hasBall()) {
                        System.out.println(GameMessage.GAME_WAS_ENDED.getMessage() + player.getName() + GameMessage.WAS_EATEN.getMessage());
                        Music death = new Music(RandomTrack.getRandomEaten(), false);
                        death.playSound();
                        return GameResult.PLAYER_WITH_BALL_EATEN;
                    }
                    Music death = new Music(RandomTrack.getRandomEaten(), false);
                    death.playSound();
                    playerIterator.remove();
                    break;
                }
            }
        }

        // Случайное перемещение других игроков
        for (Player p : field.getTeamPlayers()) {
            if (random.nextDouble() < 0.15 && !p.hasBall()) {
                p.moveRandomly(field.getFieldWidth(), field.getFieldHeight());
            }
        }

        for (Shark shark : field.getSharks()) {
            shark.moveRandomly(field.getFieldWidth(), field.getFieldHeight());
            if (shark.getDistanceTo(currentPlayer) < 5) {
                if (shark.finHit(currentPlayer, field.getGoalX(), field.getGoalY())) {
                    field.addSharkScore();
                    goal.playSound();
                    Game_Setup gameSetup = new Game_Setup(this.field);
                    gameSetup.ResetRound();
                    return GameResult.CONTINUE;
                } else {
                    if (currentPlayer.hasBall() && !field.getTeamPlayers().isEmpty()) {
                        Player oldBallHolder = currentPlayer;
                        Player newBallHolder = field.getTeamPlayers().get(random.nextInt(field.getTeamPlayers().size()));
                        if (newBallHolder == oldBallHolder && field.getTeamPlayers().size() > 1) {
                            newBallHolder = field.getTeamPlayers().get((field.getTeamPlayers().indexOf(oldBallHolder) + 1) % field.getTeamPlayers().size());
                        }
                        field.setPlayerWithBall(newBallHolder);
                        System.out.println(GameMessage.BALL_COLLECTED.getMessage() + newBallHolder.getName() + ".");
                    }
                }
            }
        }

        // Проверяем победу по очкам
        if (field.getTeamScore() >= ScoreRang) {
            System.out.println(GameMessage.SHRIMP_WINNER.getMessage() + getScore());
            return GameResult.SHRIMP_TEAM_WON;
        } else if (field.getSharkScore() >= ScoreRang) {
            System.out.println(GameMessage.SHARK_WINNER.getMessage() + getScore());
            return GameResult.SHARK_TEAM_WON;
        }

        return GameResult.CONTINUE;
    }

    private GameResult handleTimeLimitReached() throws InterruptedException {
            toys.playSound();
            System.out.println("На сегодня хватит");
            Thread.sleep(4000);
            System.exit(0);
            return null;
    }
}