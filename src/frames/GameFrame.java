package frames;

import panels.GamePanel;

import javax.swing.*;

/**
 * Frame for the main game.
 */
public class GameFrame extends JFrame {
    ImageIcon windowIcon = new ImageIcon("WindowIcon.png");
    public GameFrame(FrameSwitcher frameSwitcher) {

        GamePanel mainPanel = new GamePanel(frameSwitcher);


        setSize(1280, 720);
        setVisible(false);
        setResizable(false);

        setTitle("GAME OF LIFE");
        setIconImage(windowIcon.getImage());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        add(mainPanel);


    }

}