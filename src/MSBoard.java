
import java.util.Random;

public class MSBoard {

    private MSCell[][] squares;
    private boolean[][] revealed;
    private final int rows;
    private final int cols;
    private int numBombs;
    private int numRevealed;

    public MSBoard(int r, int c, double diff) {

        rows = r;
        cols = c;

        squares = new MSCell[r][c];
        revealed = new boolean[r][c];

        numBombs = (int)((r * c) * diff);

        // Initialize every MSCell
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                squares[i][j] = new MSCell();
            }
        }

        populateBombs(numBombs);
    }

    public MSCell getCell(int r, int c){
        return squares[r][c];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int getNumBombs() {
        return numBombs;
    }

    public int getNumRevealed() {
        numRevealed = revealedSpots();
        return numRevealed;
    }

    private int revealedSpots() {

        int count = 0;

        for (boolean[] squareRow : revealed) {
            for (boolean square : squareRow) {
                if (square) {
                    count++;
                }
            }
        }

        return count;
    }

    public boolean isRevealed(int r, int c) {
        return revealed[r][c];
    }

    public boolean isFlagged(int r, int c) {
        return squares[r][c].isFlagged();
    }

    public boolean isBombAt(int r, int c) {
        return squares[r][c].isBomb();
    }

    public int getNum(int row, int col) throws GameOverException {

        if (squares[row][col].isBomb()) {
            throw new GameOverException(squares[row][col]);
        }
        int total = 0;
        total += isBomb(row, col + 1);
        total += isBomb(row, col - 1);
        total += isBomb(row + 1, col + 1);
        total += isBomb(row + 1, col - 1);
        total += isBomb(row + 1, col);
        total += isBomb(row - 1, col + 1);
        total += isBomb(row - 1, col - 1);
        total += isBomb(row - 1, col);

        markAsRevealed(row, col);

        return total;
    }

    private void markAsRevealed(int r, int c) {

        if (!revealed[r][c]) {
            revealed[r][c] = true;
        }
    }

    public void populateBombs(int amount) {
        Random rand = new Random();
        int bombsPlaced = 0;

        while (bombsPlaced < amount) {

            int currentRow = rand.nextInt(rows);
            int currentCol = rand.nextInt(cols);

            MSCell currentSquare = check(currentRow, currentCol);

            assert currentSquare != null;
            if (!currentSquare.isBomb()) {
                currentSquare.setAsBomb();
                bombsPlaced++;
            }
        }
    }

    private int isBomb(int r, int c) {
        MSCell square = check(r, c);
        if (square == null) {
            return 0;
        }

        if (square.isBomb()) {
            return 1;
        }

        return 0;
    }

    private MSCell check(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            return null;
        }
        return squares[r][c];
    }

    public boolean setFlag(int r, int c) {
        if (revealed[r][c]) {
            return false;
        }
        squares[r][c].toggleFlagged();
        return squares[r][c].isFlagged();
    }
}
