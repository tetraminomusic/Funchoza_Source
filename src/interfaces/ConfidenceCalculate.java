package interfaces;

public interface ConfidenceCalculate {
    double confidence = 1;

    default double getConfidence() {
        return confidence;
    }

    void increaseConfidence(double amount);
    void decreaseConfidence(double amount);
}
