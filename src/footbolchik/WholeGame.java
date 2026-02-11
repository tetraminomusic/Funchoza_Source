package footbolchik;

import message.GameMessage;
import message.GameResult;
import message.MistakesMessage;
import oshibki.setup.*;

public class WholeGame {
    private int shrimpCount;
    private int sharkCount;
    private long gameSpeed = 3000;
    private volatile boolean gameRunning = false;


    public void setShrimpNumber(int shrimp) {
        //обработка ошибок, связанных с неправильным вводом числа креветок в нашей команде
        try {
            if (shrimp < 0) {
                throw new InvalidSrimpCountException(MistakesMessage.COUNT_SHRIMP_ZERO.getMessage());

            } else if (shrimp >= 100) {
                throw new InvalidSrimpCountException(MistakesMessage.COUNT_SHRIMP_OVER.getMessage());
            }
            this.shrimpCount = shrimp;
        } catch (GameConfigurationException e) {
            System.out.println(e.getMessage());
            this.shrimpCount = 4;
        }

    }

    public int getTeamScore() {
        return Field.getInstance().getTeamScore();
    }

    public int getSharkScore() {
        return Field.getInstance().getSharkScore();
    }

    public int getGameTime() {
        return Field.getInstance().getGameTime();
    }

    public int getShrimpCount() {
        return shrimpCount;
    }

    public int getSharkCount() {
        return sharkCount;
    }

    public long getGameSpeed() {
        return gameSpeed;
    }





    public void setSharkNumber(int shark) {
        try {
            if (shark < 0) {
                throw new InvalidSharkCountException(MistakesMessage.COUNT_SHARK_ZERO.getMessage());
            }
            if (shark >= 20) {
                throw new InvalidSharkCountException(MistakesMessage.COUNT_SHARK_OVER.getMessage());
            }
            this.sharkCount = shark;
        } catch (InvalidSharkCountException e) {
            System.out.println(e.getMessage());
            this.sharkCount = 3;
        }
    }

    public void setGameSpeed(long speed) {

        //обработка ошибки, связанной с некорректным вводом параметра скорости для игры
        try {
            if (speed <= 0) {
                throw new InvalidGameSpeedException(MistakesMessage.COUNT_SPEED_ZERO.getMessage());
            }
            else if (speed <= 1000) {
                throw new InvalidGameSpeedException(MistakesMessage.COUNT_SPEED_OVER.getMessage());
            }
            gameSpeed = speed;
        } catch (InvalidGameSpeedException e) {
            System.out.println(e.getMessage());
            gameSpeed = 3000;
        }

    }
    Field gameField = Field.getInstance();
    RunTurn gameEngine = new RunTurn(gameField);
    Game_Setup gameSetup = new Game_Setup(gameField);
    //Music trap = new Music("trap.mp3", true);


    public void setScoreRang(int score) {
        try {
            if (score <= 0) {
                throw new InvalidScoreRangException(MistakesMessage.COUNT_SCORE_ZERO.getMessage());
            } else if (score >= 15) {
                throw new InvalidScoreRangException(MistakesMessage.COUNT_SCORE_OVER.getMessage());
            }
            gameEngine.setScoreRang(score);
        } catch (InvalidScoreRangException e) {
            System.out.println(e.getMessage());
            gameEngine.setScoreRang(5);
        }
    }

    public void setFieldSize(int width, int height) {

        // обработка ошибок неправильно ввода в значение размера полей
        try {
            if (width <= 0 || height <= 0) {
                throw new InvalidFieldSizeException(MistakesMessage.COUNT_FIELD_ZERO.getMessage());
            }
            else if (width >= 100 || height >= 100) {
                throw new InvalidFieldSizeException(MistakesMessage.COUNT_FIELD_OVER.getMessage());
            }
            gameField.SetFieldSize(width, height);
        } catch (InvalidFieldSizeException e) {
            System.out.println(e.getMessage());
            gameField.SetFieldSize(20, 15);
        }

    }
    public GameResult run() {
        gameRunning = true;
        if (gameField == null) {
            throw new IllegalStateException(MistakesMessage.FIELD_FAIL_SET.getMessage());
        }

        gameSetup.initializeGame(shrimpCount, sharkCount);
        gameEngine.resetTurns();
        while(true)
        {
            GameResult result = gameEngine.playTurn();

            if (result != GameResult.CONTINUE) {
                gameRunning = false;
                return result;
            }

            try {
                Thread.sleep(gameSpeed);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                GameMessage.GAME_WAS_STOPPED.print();
                gameRunning = false;
                return GameResult.CONTINUE;
            }
        }

    }

    public void stopGame() {
        gameRunning = false;

    }


}