import javax.swing.*;
import java.awt.*;

public class MSLabel extends JLabel {
    private final int row;
    private final int col;

    public MSLabel(int row, int col){
        this.row = row;
        this.col = col;
        setPreferredSize(new Dimension(40,40));
    }

    private ImageIcon getImage(String name){
        return new ImageIcon("MineSweeperIcons/" + name + ".png");
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public void showNum(int n){
        if (n == 0){
            setIcon(getImage("Blank"));
        }
        else{
            setIcon(getImage(String.valueOf(n)));
        }
    }

    public void showBomb() {
        setIcon(getImage("Bomb"));
    }

    public void showFlag(boolean marked){
        if (marked){
            setIcon(getImage("Flag"));
        }
        else{
            setIcon(getImage("Blank"));
        }
    }
}
