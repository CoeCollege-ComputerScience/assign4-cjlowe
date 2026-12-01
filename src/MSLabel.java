import javax.swing.*;
import java.awt.*;

public class MSLabel extends JLabel {
    private final int row;
    private final int col;

    public MSLabel(int row, int col){
        this.row = row;
        this.col = col;
        setPreferredSize(new Dimension(40,40));
        setOpaque(true);
        changeIcon("Empty");
    }

    private ImageIcon getImage(String name){
        return new ImageIcon("MineSweeperIcons/" + name + ".png");
    }

    private void changeIcon(String name){ //tried to make buttons always next to eachother, failed

        Image image = getImage(name).getImage();
//        int height = this.getHeight();
//        int width = this.getWidth();
        int height = 40;
        int width = 40;
        Image scaledImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon returned = new ImageIcon(scaledImage);
        setIcon(returned);

    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public void showNum(int n){
        if (n == 0){
            changeIcon("Blank");
        }
        else{
            changeIcon(String.valueOf(n));
        }
    }

    public void showNum(int n, boolean flagged){
        if (flagged){
            changeIcon("BadFlag");
        }
        else if (n == 0){
            changeIcon("Blank");
        }
        else{
            changeIcon(String.valueOf(n));
        }
    }

    public void showBomb(boolean exploded) {
        if (!exploded) {
            changeIcon("Bomb");
        }
        else{
            changeIcon("Explode");
        }
    }

    public void showFlag(boolean marked){
        if (marked){
            changeIcon("Flag");
        }
        else{
            changeIcon("Empty");
        }
    }
}
