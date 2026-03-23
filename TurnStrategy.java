public interface TurnStrategy {
    boolean shouldContinue(int diceValue, int consecutiveSixCount);
    boolean isTurnLost(int diceValue, int consecutiveSixCount);
}
