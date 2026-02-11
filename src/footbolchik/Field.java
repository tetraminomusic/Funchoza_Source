package footbolchik;

import mrazi.*;
import message.MistakesMessage;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Field {
    private static Field instance;
    private int FIELD_WIDTH;
    private int FIELD_HEIGHT;
    private int GOAL_X = FIELD_WIDTH / 2;
    private int GOAL_Y_LEFT = 0;

    protected List<Player> teamPlayers;
    protected List<Shark> sharks;
    protected Player playerWithBall;
    protected Snail snail;

    private int teamScore = 0;
    private int sharkScore = 0;
    private int gameTime = 0;
    protected Random random = new Random();


    private Field() {
        teamPlayers = new ArrayList<>();
        sharks = new ArrayList<>();
    }

    public void SetFieldSize(int width, int height) {
        this.FIELD_WIDTH = width;
        this.FIELD_HEIGHT = height;
    }

    public static Field getInstance() {
        if (instance == null) {
            instance = new Field();
        }
        return instance;
    }
    public int getFieldWidth() { return FIELD_WIDTH; }
    public int getFieldHeight() { return FIELD_HEIGHT; }
    public int getGoalX() {
        if (FIELD_WIDTH == 0) {
            throw new IllegalStateException(MistakesMessage.FIELD_FAIL_WIDTH.getMessage());
        }
        return GOAL_X;
    }
    public int getGoalY() {
        return GOAL_Y_LEFT;
    }

    public List<Player> getTeamPlayers() {

        if (teamPlayers.isEmpty()) {
            throw new IllegalStateException(MistakesMessage.FIELD_FAIL_SHRIMP_GET.getMessage());
        }
        return teamPlayers;
    }


    public List<Shark> getSharks() {
        if (sharks.isEmpty()) {
            throw new IllegalStateException(MistakesMessage.FIELD_FAIL_SHARK_GET.getMessage());
        }
        return sharks;
    }

    public Player getPlayerWithBall() { return playerWithBall; }

    public void setPlayerWithBall(Player playerWithBall) {
        if (this.playerWithBall != null) {
            this.playerWithBall.setHasBall(false);
        }
        this.playerWithBall = playerWithBall;
        if (playerWithBall != null) {
            playerWithBall.setHasBall(true);
        }
    }

    public int getTeamScore() { return teamScore; }
    public int getSharkScore() { return sharkScore; }
    public void addTeamScore() { this.teamScore++; }
    public void addSharkScore() { this.sharkScore++; }

    public void setTeamScore(int teamScore) { this.teamScore = teamScore; }
    public void setSharkScore(int SharkScore) { this.sharkScore = SharkScore; }
    public void setGameTime(int gameTime) { this.gameTime = gameTime; }

    public int getGameTime() { return gameTime; }
    public void incrementGameTime() { this.gameTime++; }

}