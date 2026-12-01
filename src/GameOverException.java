public class GameOverException extends Exception {
    private String WIN;
    private String LOSE;
    private String msg;
    private MSCell cause;

    public GameOverException(MSCell last){
        cause = last;
        if (last.isBomb()){
            msg = "LOSE";
        }
        else{
            msg = "WIN";
        }
    }

    public MSCell getCell(){
        return cause;
    }

    public String getMessage(){
        return msg;
    }
}
