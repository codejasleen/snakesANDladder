public class LadderValidator {
     static boolean isValid(Jump jump) {
        return jump.start < jump.end;
    }
}
