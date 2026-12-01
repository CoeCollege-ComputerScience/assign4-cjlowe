import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MSView extends JPanel {
    private MSLabel[][] labels;
    private MSController controller;
    private MSListener ml;
    private JLabel message;


    public MSView(int r, int c) {
        labels = new MSLabel[r][c];
        setLayout(new BorderLayout());

        message = new JLabel("Minesweeper", JLabel.CENTER);
        message.setFont(new Font("Arial", Font.BOLD, 24));
        add(message, BorderLayout.NORTH);

        // Create a separate panel for the squares
        JPanel board = new JPanel(new GridLayout(r, c, 0, 0));
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                labels[i][j] = new MSLabel(i, j);
                board.add(labels[i][j]);
            }
        }
        add(board, BorderLayout.CENTER);
    }

    public void showMessage(String text){
        message.setText(text);
    }


    public void setController(MSController selected) {
        controller = selected;
        ml = new MSListener();

        for (int i = 0; i < labels.length; i++) {
            for (int j = 0; j < labels[i].length; j++) {
                labels[i][j].addMouseListener(ml);
            }
        }
    }

    public void showNum(int r, int c, int n) {
        labels[r][c].showNum(n);
    }

    public void showNum(int r, int c, int n, boolean flagged) {
        labels[r][c].showNum(n, flagged);
    }

    public void showBomb(int r, int c, boolean exploded) {
        labels[r][c].showBomb(exploded);
    }

    public void showFlag(int r, int c, boolean marked) {
        labels[r][c].showFlag(marked);
    }



    public class MSListener implements MouseListener {
        public MSListener(){}

        public void mouseClicked(MouseEvent e){
            MSLabel clicked = (MSLabel) e.getSource();
            int r = clicked.getRow();
            int c = clicked.getCol();

            if (SwingUtilities.isRightMouseButton(e)){
                controller.onFlag(r,c);
            }
            else if (SwingUtilities.isLeftMouseButton(e)){
                controller.onReveal(r,c);
            }
        }

        public void mousePressed(MouseEvent e){

        }

        public void mouseReleased(MouseEvent e){

        }

        public void mouseEntered(MouseEvent e){

        }

        public void mouseExited(MouseEvent e){

        }
    }
}
