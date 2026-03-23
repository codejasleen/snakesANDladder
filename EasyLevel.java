public class EasyLevel implements TurnStrategy {
    public boolean shouldContinue(int diceValue, int consecutiveSixCount) {
        return diceValue == 6;
    }
    public boolean isTurnLost(int diceValue, int consecutiveSixCount){
        return false;
    }

}
