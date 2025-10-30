package frames;

import panels.MenuPanel;

import javax.swing.*;

/**
 * Frame far the main menu.
 */
public class MenuFrame extends JFrame {
    ImageIcon windowIcon = new ImageIcon("WindowIcon.png");
    public MenuFrame(FrameSwitcher frameSwitcher) {
        MenuPanel menuPanel = new MenuPanel(frameSwitcher);

        setSize(1280, 720);
        setVisible(true);
        setResizable(false);

        setTitle("GAME OF LIFE");
        setIconImage(windowIcon.getImage());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        add(menuPanel);
    }
}