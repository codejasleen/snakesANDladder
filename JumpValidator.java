import java.util.List;

public class JumpValidator {

    static boolean isValid(Jump jump, List<Jump> existing, int size) {

        if (jump.start == 1 || jump.start == size) return false;

        for (int i = 0; i < existing.size(); i++) {
            Jump j = existing.get(i);

     if (j.start == jump.start) {
        return false;
      }
}

        if (SnakeValidator.isValid(jump)) return true;
        if (LadderValidator.isValid(jump)) return true;

        return false;
    }
}

