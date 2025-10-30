package panels;

import frames.FrameSwitcher;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Menu panel for menu frame.
 */

public class MenuPanel extends JPanel implements ActionListener {
    ImageIcon title = new ImageIcon("GameOfLifeMenu2.png");
    JLabel backround = new JLabel();
    JButton playB = new JButton();
    JButton rulesB = new JButton();
    FrameSwitcher frameSwitcher;

    public MenuPanel(FrameSwitcher frameSwitcher) {
        this.frameSwitcher = frameSwitcher;


        setBounds(0, 0, 1280, 720);
        setLayout(null);


        backround.setIcon(title);
        backround.setOpaque(true);
        backround.setBounds(0, 0, 1280, 720);


        playB.setBounds(448, 498, 224, 66);
        playB.setVisible(true);
        playB.setBackground(Color.WHITE);
        playB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        playB.setText("PLAY");
        playB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        playB.setForeground(Color.BLACK);
        playB.setFocusable(false);
        playB.addActionListener(this);


        rulesB.setBounds(704, 498, 224, 66);
        rulesB.setVisible(true);
        rulesB.setBackground(Color.WHITE);
        rulesB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        rulesB.setText("RULES");
        rulesB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        rulesB.setForeground(Color.BLACK);
        rulesB.setFocusable(false);
        rulesB.addActionListener(this);


        add(playB);
        add(rulesB);
        add(backround);


    }

    /**
     * This method is for switching between rules and game frames, when buttons are clicked.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == playB) {
            frameSwitcher.toGame();
        }

        if (e.getSource() == rulesB) {
            frameSwitcher.toRules();
        }
    }
}