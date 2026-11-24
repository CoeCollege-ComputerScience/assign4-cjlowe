import java.util.Random;

public class MSBoard {
    private MSCell[][] squares;
    private int rows;
    private int cols;
    private int numBombs;
    private int numRevealed;

    public MSBoard(int r, int c, double diff){
        rows = r;
        cols = c;
        squares = new MSCell[r][c];
        numBombs = (int)((r * c) * diff);
        populateBombs(numBombs);
    }

    public int getNum(int row, int col) throws GameOverException {
        if (squares[row][col].isBomb()){
            throw new GameOverException("LOSE");
        }
        else if (numRevealed == (rows * cols - numBombs)){
            throw new GameOverException("WIN");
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

        return total;
    }

    private void populateBombs(int amount){
        Random rand = new Random();
        int bombsPlaced = 0;
        while (bombsPlaced < amount){
            int currentRow = rand.nextInt(rows);
            int currentCol = rand.nextInt(cols);
            MSCell currentSquare = check(currentRow, currentCol);
            if (!currentSquare.isBomb()){
                currentSquare.setAsBomb();
                bombsPlaced++;
            }
        }
    }

    private int isBomb(int r, int c){
        MSCell square = check(r,c);
        if (square == null){
            return 0;
        }
        else if (squares[r][c].isBomb()){
            return 1;
        }
        else {
            return 0;
        }
    }

    private MSCell check(int r, int c){
        try {
            MSCell selected = squares[r][c];
            return selected;
        }
        catch (ArrayIndexOutOfBoundsException e){
            return null;
        }
    }

    private boolean setFlag(){
        return false;
    }
}
