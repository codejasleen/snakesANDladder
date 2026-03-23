import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    int size;
    Map<Integer,Integer>jumps;

     public Board(int n, List<Jump> jumpList) {
        this.size = n * n;
        this.jumps = new HashMap<>();

        for (Jump j : jumpList) {
            jumps.put(j.start, j.end);
        }
    }

    public int getFinalPosition(int position) {
        while (jumps.containsKey(position)) {
            position = jumps.get(position);
        }
        return position;
    }
    public int getSize() {
        return size;
    }
}
