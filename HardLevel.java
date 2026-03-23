public class HardLevel implements TurnStrategy{
    public boolean shouldContinue(int diceValue, int consecutiveSixCount) {
        return diceValue == 6 && consecutiveSixCount < 3;
    }

    @Override
    public boolean isTurnLost(int diceValue, int consecutiveSixCount) {
        return diceValue == 6 && consecutiveSixCount >= 3;
    }
}
