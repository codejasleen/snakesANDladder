import java.util.ArrayList;
import java.util.List;

public class GameFactory {
    public static Game createGame(int n,int playercount,String level,Dice dice){
List<Player> players = new ArrayList<>();
        for (int i = 1; i <= playercount; i++) {
            players.add(new Player("Player" + i));
        }
        Board board=BoardFactory.createBoard(n);
    TurnStrategy strategy;
    if (level.equals("HARD")) {
    strategy = new HardLevel();
    } else {
    strategy = new EasyLevel();
     }
        return new Game(board, players, strategy,dice);
    }
}
