import java.util.List;

public class BoardFactory {
    public static Board createBoard(int n){
   List<Jump> jumps = Jumpgenerator.generate(n);

        return new Board(n, jumps);
    }
}
