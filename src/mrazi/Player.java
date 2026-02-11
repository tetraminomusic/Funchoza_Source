package mrazi;
import message.GameMessage;
import interfaces.ConfidenceCalculate;

public abstract class Player extends Game_object implements ConfidenceCalculate {
    protected double confidence;
    protected boolean hasBall;
    protected String name;

    public Player(int x, int y, String name) {
        super(x, y);
        this.name = name;
        this.confidence = 1.0;
        this.hasBall = false;
    }

    public boolean hasBall() {
        return hasBall;
    }

    public void setHasBall(boolean hasBall) {
        this.hasBall = hasBall;
    }

    @Override
    public double getConfidence() {
        return confidence;
    }

    @Override
    public void increaseConfidence(double amount) {
        this.confidence += amount;
        if (this.confidence > 2.0) {
            this.confidence = 2.0;
        }
    }

    @Override
    public void decreaseConfidence(double amount) {
        this.confidence -= amount;
        if (this.confidence < 0.1) {
            this.confidence = 0.1;
        }
    }

    public String changeShrimpCase(String name) {
        if (name == null || !name.startsWith("Креветка")) return name;

        String[] parts = name.split(" ");
        if (parts.length == 2) {
            return "Креветке " + parts[1];
        }
        return name;
    }

    public String getName() {
        return name;
    }

    public Player pass(java.util.List<Player> teamPlayers, double passRange) {
        Player closestPlayer = null;
        double minDistance = Double.MAX_VALUE;

        for (Player p : teamPlayers) { // находим ближайшего к нам игрока
            if (p != this) {
                double distance = getDistanceTo(p);
                if (distance < passRange && distance < minDistance) {
                    minDistance = distance;
                    closestPlayer = p;
                }
            }
        }

        if (closestPlayer != null) {
            System.out.println(this.name + " передал мяч " + changeShrimpCase(closestPlayer.getName()) + ".");
            this.setHasBall(false);
            closestPlayer.setHasBall(true);
            return closestPlayer;
        } else {
            System.out.println(this.name + GameMessage.NO_WAY_FOR_PASS.getMessage());
            return null;
        }
    }

    public boolean shoot(int goalX, int goalY) {
        double distanceToGoal = getDistanceTo(new Game_object(goalX, goalY) {
        });
        double baseChance = 2.0 - (distanceToGoal / 8.0); // шанс забить на основе расстояния до ворот

        if (baseChance < 0.4) baseChance = 0.4; // порог шанса

        double finalChance = baseChance * confidence;
        if (finalChance > 1.0) finalChance = 1.0;

        if (random.nextDouble() < finalChance) {
            System.out.println(this.name + " ЗАБИВАЕТ ГОЛ!");
            return true;
        } else {
            System.out.println(this.name + " промахнулся по воротам.");
            return false;
        }
    }
}