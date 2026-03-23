import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jumpgenerator {
     public static List<Jump> generate(int n) {
        List<Jump> jumps = new ArrayList<>();
        Random rand = new Random();
        int size = n * n;

        while (jumps.size() < 2 * n) {
            int start = rand.nextInt(size - 1) + 2;
            int end = rand.nextInt(size - 1) + 2;

            Jump jump = new Jump(start, end);

            if (JumpValidator.isValid(jump, jumps, size)) {
                jumps.add(jump);
            }
        }

        return jumps;
}
}
