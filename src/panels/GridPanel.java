package panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 * Panel where is the whole function of the game.
 */

public class GridPanel extends JPanel implements MouseListener {
    private final int tileSize = 15;
    private final int rows = 44;
    private final int cols = 44;
    private int gridWidth = tileSize * cols;
    private int gridHeight = tileSize * rows;
    protected boolean[][] cell = new boolean[cols][rows];
    Timer timer;
    private boolean inProgress = false;

    public GridPanel() {
        timer = new Timer(200, e -> nextStep());

        setBounds(10, 10, gridWidth, gridHeight);
        setBackground(new Color(228, 228, 228));
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        addMouseListener(this);

    }

    /**
     * It's paints the whole grid with each cell.
     * @param g the <code>Graphics</code> object to protect
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderingGrid(g);
    }

    /**
     * This method renders black rectangles on every x,y coordinates, that are big as the tileSize.
     * @param g Parameter "g" is a parameter for object g, that is for graphics.
     */
    public void renderingGrid(Graphics g) {
        int x = 0;
        int y = 0;

        selectingCell(g);
        g.setColor(Color.BLACK);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                g.drawRect(x, y, tileSize, tileSize);
                x += tileSize;
            }
            y = y + tileSize;
            x = 0;
        }
    }

    /**
     * This method is for selecting each cell in grid. It checks if the cell is alive and if yes it sets the color.
     * And then it fills the rectangle with that color.
     * @param g Parameter "g" is a parameter for object g, that is for graphics.
     */
    public void selectingCell(Graphics g) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (cell[i][j]) {
                    g.setColor(new Color(74, 192, 192));
                } else {
                    g.setColor(Color.WHITE);
                }
                g.fillRect(i * tileSize, j * tileSize, tileSize, tileSize);
            }

        }

    }

    /**
     *This repaints next step, according to the rules and thanks to count of alive neighbours.
     */
    public void nextStep() {
        boolean[][] next = new boolean[cols][rows];

        for (int x = 0; x < cols; x++) {
            for (int y = 0; y < rows; y++) {

                int aliveNeigh = getAliveNeigh(x, y);

                if (cell[x][y]) {

                    if (aliveNeigh < 2 || aliveNeigh > 3) {
                        next[x][y] = false;
                    } else {
                        next[x][y] = true;
                    }

                } else {

                    if (aliveNeigh == 3) {
                        next[x][y] = true;
                    }
                }
            }
        }

        cell = next;
        repaint();

    }

    /**
     * It looks for alive cells around the living one. Each cell can have 8 neighbours.
     * If the neighbour cell is in the grid, and it's alive than it add +1 to aliveNeigh.
     *
     * This is the link where I got the for cycles in this method. I found it in his getNeighborCount() method.
     * https://github.com/1and1/game-of-life/blob/master/src/main/java/com/oneandone/gameoflife/BooleanFieldImpl.java
     *
     * @param posX Is parameter for x position.
     * @param posY Is parameter for y position.
     * @return It returns the count of alive neighbours.
     */
    private int getAliveNeigh(int posX, int posY) {
        int aliveNeigh = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                if (i == 0 && j == 0) {
                    continue;
                }

                int neighRow = posX + i;
                int neighCol = posY + j;

                if (neighRow >= 0 && neighRow < rows && neighCol >= 0 && neighCol < cols) {

                    if (cell[neighRow][neighCol]) {
                        aliveNeigh++;
                    }
                }
            }
        }
        return aliveNeigh;
    }

    /**
     * It sets all cells as dead, so white. And then it repaints.
     */
    public void clearGrid() {
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                cell[i][j] = false;
            }
        }
        repaint();
    }

    /**
     * If it's not running then it starts the timer.
     */
    public void startTime() {
        if (!inProgress) {
            timer.start();
            inProgress = true;
        }
    }

    /**
     * If it's running then it stops the timer.
     */
    public void stopTime() {
        if (inProgress) {
            timer.stop();
            inProgress = false;
        }
    }

    /**
     * This method renders alive cells on preset position to make glider.
     */
    public void renderGlider() {
        cell[5][5] = true;
        cell[6][6] = true;
        cell[7][4] = true;
        cell[7][5] = true;
        cell[7][6] = true;
        repaint();
    }

    /**
     * This method paints alive cells on preset position to make eater.
     */
    public void renderEater() {
        cell[42][40] = true;
        cell[41][40] = true;
        cell[41][39] = true;
        cell[41][38] = true;
        cell[40][37] = true;
        cell[39][37] = true;
        cell[39][38] = true;
        repaint();
    }

    /**
     * Calculates the cursor's coordinates based on the tile size and changing
     * the corresponding alive and dead cells when clicked.
     *
     * @param e the mouse event to be processed
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        int col = e.getX() / tileSize;
        int row = e.getY() / tileSize;

        if (col >= 0 && col < cols && row >= 0 && row < rows) {
            cell[col][row] = !cell[col][row];
            repaint();
        }
    }




    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

}