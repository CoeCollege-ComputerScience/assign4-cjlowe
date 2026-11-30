public class MSController {

    private MSBoard model;
    private MSView view;
    private boolean gameOver;

    public MSController(int rows, int cols, double difficulty) {

        model = new MSBoard(rows, cols, difficulty); //creates bombs in MSBoard
        view = new MSView(rows, cols); //creates UI for user
        view.setController(this); //Tells the UI where to look for user input
        gameOver = false;
    }

    public void onReveal(int r, int c) {
        if (gameOver) {
            return ;
        }
        try {
            int num = model.getNum(r, c);
            view.showNum(r, c, num);
            if (num == 0) {
                revealAdjacent(r, c);
            }
        }
        catch (GameOverException e) {
            gameOver = true;
            revealAll();
        }
    }

    public void onFlag(int r, int c) {

        if (gameOver) return;

        boolean marked = model.setFlag(r, c);

        view.showFlag(r, c, 0, marked);
    }

    public void revealAll() {

        for (int r = 0; r < model.getRows(); r++) {

            for (int c = 0; c < model.getCols(); c++) {

                try {

                    int num = model.getNum(r, c);
                    view.showNum(r, c, num);

                } catch (GameOverException e) {

                    view.showBomb(r, c);
                }
            }
        }
    }

    public void revealAdjacent(int r, int c) {

        for (int dr = -1; dr <= 1; dr++) {

            for (int dc = -1; dc <= 1; dc++) {

                if (dr == 0 && dc == 0) continue;

                int nr = r + dr;
                int nc = c + dc;

                if (nr >= 0 && nr < model.getRows()
                        && nc >= 0 && nc < model.getCols()) {

                    onReveal(nr, nc);
                }
            }
        }
    }
}