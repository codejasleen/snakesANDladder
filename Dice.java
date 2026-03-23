import java.util.Random;
public class Dice {
    private Random random;
    public int roll(){
         return random.nextInt(6) + 1;
    };
}
