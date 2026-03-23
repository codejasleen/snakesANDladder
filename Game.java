import java.util.*;

public class Game {

    private Board board;
    private Queue<Player> players;
    private Dice dice;
    private TurnStrategy strategy;
    private List<Player> ranking;

    public Game(Board board, List<Player> playerList, TurnStrategy strategy, Dice dice) {
        this.board = board;
        this.players = new LinkedList<>(playerList);
        this.strategy = strategy;
        this.dice = dice;
        this.ranking = new ArrayList<>();
    }

    public void start() {

        while (!players.isEmpty()) {

            Player currentPlayer = players.poll();

            if (currentPlayer.isFinished()) {
                continue;
            }

            playTurn(currentPlayer);

            if (!currentPlayer.isFinished()) {
                players.offer(currentPlayer);
            }
        }

        printRanking();
    }

    private void playTurn(Player player) {

        int consecutiveSix = 0;
        boolean continueTurn = true;

        while (continueTurn) {

            int diceValue = dice.roll();

            // update consecutive six count
            if (diceValue == 6) {
                consecutiveSix++;
            } else {
                consecutiveSix = 0;
            }

            // check if turn lost (Hard rule handled by strategy)
            if (strategy.isTurnLost(diceValue, consecutiveSix)) {
                return;
            }

            int newPosition = player.getPosition() + diceValue;

            // exact match rule
            if (newPosition <= board.getSize()) {
                newPosition = board.getFinalPosition(newPosition);
                player.setPosition(newPosition);
            }


            // check win
            if (player.getPosition() == board.getSize()) {
                player.setFinished(true);
                ranking.add(player);
                return;
            }

            continueTurn = strategy.shouldContinue(diceValue, consecutiveSix);
        }
    }

    private void printRanking() {

        System.out.println("\nFinal Rankings:");

        for (int i = 0; i < ranking.size(); i++) {
            System.out.println((i + 1) + ". " + ranking.get(i));
        }
    }
}