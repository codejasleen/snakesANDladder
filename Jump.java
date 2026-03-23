public class Jump {
    int start;
    int end;
    
 public Jump(int start, int end) {
        this.start = start;
        this.end = end;
    }
    boolean isSnake(){
   return start>end;
    }
    boolean isLadder(){
        return start<end;
    }
}
