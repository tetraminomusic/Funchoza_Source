package mrazi;

public class Shrimp extends Player {
    private static int shrimpCounter = 0;

    public Shrimp(int x, int y) {
        super(x, y, "Креветка " + (++shrimpCounter));
    }
}