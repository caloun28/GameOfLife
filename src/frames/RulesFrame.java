package frames;

import javax.swing.*;

import panels.RulesPanel;

import java.io.IOException;

/**
 * Frame for rules.
 */

public class RulesFrame extends JFrame {
    RulesPanel ruP;
    ImageIcon windowIcon = new ImageIcon("WindowIcon.png");
    public RulesFrame(FrameSwitcher frameSwitcher){

        try {
            ruP = new RulesPanel(frameSwitcher);
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }

        setSize(1280, 720);
        setVisible(false);
        setResizable(false);

        setTitle("GAME OF LIFE");
        setIconImage(windowIcon.getImage());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        add(ruP);
    }
}