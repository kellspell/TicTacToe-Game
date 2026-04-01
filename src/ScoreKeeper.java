public class ScoreKeeper {

    private int player1Wins;
    private int player2Wins;
    private int draws;

    public ScoreKeeper() {
        player1Wins = 0;
        player2Wins = 0;
        draws = 0;
    }

    public void recordWin(int playerNumber) {
        if (playerNumber == 1) player1Wins++;
        else if (playerNumber == 2) player2Wins++;
    }

    public void recordDraw() {
        draws++;
    }

    public void displayStats() {
        System.out.println("=== Game Statistics ===");
        System.out.println("Player 1 Wins: " + player1Wins);
        System.out.println("Player 2 Wins: " + player2Wins);
        System.out.println("Draws: " + draws);
    }
}
