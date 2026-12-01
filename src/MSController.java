
public class MSController {

    private MSBoard model;
    private MSView view;
    private boolean gameOver;

    public MSController(int rows, int cols, double difficulty) {
        model = new MSBoard(rows, cols, difficulty);
        view = new MSView(rows, cols);
        view.setController(this);
        gameOver = false;
    }

    public void onReveal(int r, int c) {
        if (gameOver) { // turn off interactivity
            return;
        }
        if (model.isRevealed(r, c) || model.isFlagged(r, c)) {
            return;
        }
        try { // see if this move causes game over
            int num = model.getNum(r, c);
            view.showNum(r, c, num);
            if (num == 0) {
                revealAdjacent(r, c);
            }

            if (!gameOver && model.getNumRevealed() == model.getRows() * model.getCols() - model.getNumBombs()) {
                gameOver = true;
                revealAll(new GameOverException(new MSCell()));
            }

        }
        catch (GameOverException e) {
            gameOver = true;
            revealAll(e);
            System.out.println("You " + e.getMessage() + "!");
        }
    }

    public void onFlag(int r, int c) {
        if (gameOver) {
            return;
        }
        if (model.isRevealed(r, c)) {
            return;
        }
        boolean marked = model.setFlag(r, c);
        view.showFlag(r, c, marked); // show flag at row r, col c, whether it's marked
    }

    // reveals every square on the board
    public void revealAll(GameOverException j) {
        if (j.getMessage().equalsIgnoreCase("WIN")){
            view.showMessage("YOU WIN!");
        }
        else{
            view.showMessage("YOU LOSE");
        }
        MSCell target = j.getCell();
        boolean flagged;
        for (int r = 0; r < model.getRows(); r++) {
            for (int c = 0; c < model.getCols(); c++) {
                flagged = model.isFlagged(r,c);
                if (model.getCell(r,c) == target){ //if selected button is the cause of win/lose
                    if (target.isBomb()){
                        view.showBomb(r,c,true);
                    }
                    else {
                        handleNum(r,c, flagged);
                    }
                }
                else if (model.isBombAt(r, c)){
                    view.showBomb(r, c, false);
                }
                else {
                    handleNum(r,c, flagged);
                }
            }
        }
    }

    private void handleNum(int r, int c, boolean flagged){
        try {
            int num = model.getNum(r, c);
            view.showNum(r, c, num, flagged);
        }
        catch (GameOverException e){

        }
    }

    // Reveals all eight neighboring squares
    public void revealAdjacent(int r, int c) {
        for (int cR = -1; cR <= 1; cR++) { // cR = Change in R
            for (int cC = -1; cC <= 1; cC++) { // cC Change in C
                if (cR == 0 && cC == 0) {
                    continue;
                }

                int currentR = r + cR;
                int currentC = c + cC;

                // checking that the neighboring square is on the board
                if (currentR >= 0 && currentR < model.getRows() && currentC >= 0 && currentC < model.getCols()) {
                    // don't reveal the same square twice
                    if (!model.isRevealed(currentR, currentC) && !model.isFlagged(currentR, currentC)) {
                        onReveal(currentR, currentC);
                    }
                }
            }
        }
    }

    // Allows the program to access the view
    public MSView getView() {
        return view;
    }
}
