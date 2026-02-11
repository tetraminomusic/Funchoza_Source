package mrazi;

import interfaces.*;

import java.util.Objects;
import java.util.Random;

public abstract class Game_object implements DistantCalculate, RandomMove {
    private int x;
    private int y;
    protected Random random = new Random();

    public Game_object(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return String.format("%s[x=%d, y=%d]", this.getClass().getSimpleName(), x, y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Game_object that = (Game_object) o;
        return x == that.x && y == that.y;
    }

    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }

}