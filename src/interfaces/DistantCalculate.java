package interfaces;

import mrazi.Game_object;

public interface DistantCalculate {
    int getX();
    int getY();

    default double getDistanceTo(Game_object other) {
        return Math.sqrt(Math.pow(this.getX() - other.getX(), 2) + Math.pow(this.getY() - other.getY(), 2));
    }
}
