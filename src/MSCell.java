public class MSCell {
    private boolean isBomb;
    private boolean isFlagged;
    private boolean isRevealed;

    public MSCell(){
        isRevealed = false;
        isBomb = false;
        isFlagged = false;
    }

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

    public void reveal(){
        isRevealed = true;
    }

    public boolean isRevealed(){
        return isRevealed;
    }
}
