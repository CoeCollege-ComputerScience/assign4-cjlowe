public class MSCell {
    private boolean isBomb;
    private boolean isFlagged;

    public MSCell(){}

    public void setAsBomb(){
        isBomb = true;
    }

    public void toggleFlagged(){
        isFlagged = !isFlagged;
    }

    public boolean isBomb(){
        return isBomb;
    }

    public boolean isFlagged(){
        return isFlagged;
    }
}
