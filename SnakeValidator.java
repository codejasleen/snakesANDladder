public class SnakeValidator {
    static boolean isValid(Jump jump) {
        return jump.start > jump.end;
    }
}
