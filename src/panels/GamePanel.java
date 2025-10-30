package panels;

import frames.FrameSwitcher;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main panel for game frame.
 */
public class GamePanel extends JPanel implements ActionListener {
    GridPanel grid = new GridPanel();
    ImageIcon title = new ImageIcon("GameOfLife.png");
    JLabel logo = new JLabel();
    JButton startB = new JButton();
    JButton stopB = new JButton();
    JButton clearB = new JButton();
    JButton menuB = new JButton();
    JButton gliderB = new JButton();
    JButton eaterB = new JButton();
    JButton nextB = new JButton();
    FrameSwitcher frameSwitcher;


    public GamePanel(FrameSwitcher frameSwitcher) {
        this.frameSwitcher = frameSwitcher;


        setBounds(0, 0, 1280, 720);
        setBackground(new Color(67, 137, 137));
        setLayout(null);


        logo.setIcon(title);
        logo.setOpaque(true);
        logo.setBounds(640, 0, 550, 300);


        startB.setBounds(700, 360, 160, 80);
        startB.setVisible(true);
        startB.setBackground(new Color(74, 192, 192));
        startB.setBorder(BorderFactory.createLineBorder(new Color(53, 98, 98), 4));
        startB.setText("START");
        startB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        startB.setForeground(Color.BLACK);
        startB.setFocusable(false);
        startB.addActionListener(this);


        stopB.setBounds(890, 360, 160, 80);
        stopB.setVisible(true);
        stopB.setBackground(new Color(74, 192, 192));
        stopB.setBorder(BorderFactory.createLineBorder(new Color(53, 98, 98), 4));
        stopB.setText("STOP");
        stopB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        stopB.setForeground(Color.BLACK);
        stopB.setFocusable(false);
        stopB.addActionListener(this);


        clearB.setBounds(1080, 360, 160, 80);
        clearB.setVisible(true);
        clearB.setBackground(new Color(74, 192, 192));
        clearB.setBorder(BorderFactory.createLineBorder(new Color(53, 98, 98), 4));
        clearB.setText("CLEAR");
        clearB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        clearB.setForeground(Color.BLACK);
        clearB.setFocusable(false);
        clearB.addActionListener(this);


        menuB.setBounds(700, 580, 540, 80);
        menuB.setVisible(true);
        menuB.setBackground(new Color(74, 192, 192));
        menuB.setBorder(BorderFactory.createLineBorder(new Color(53, 98, 98), 4));
        menuB.setText("MENU");
        menuB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        menuB.setForeground(Color.BLACK);
        menuB.setFocusable(false);
        menuB.addActionListener(this);


        gliderB.setBounds(700, 470, 160, 80);
        gliderB.setVisible(true);
        gliderB.setBackground(new Color(74, 192, 192));
        gliderB.setBorder(BorderFactory.createLineBorder(new Color(53, 98, 98), 4));
        gliderB.setText("GLIDER");
        gliderB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        gliderB.setForeground(Color.BLACK);
        gliderB.setFocusable(false);
        gliderB.addActionListener(this);

        eaterB.setBounds(1080, 470, 160, 80);
        eaterB.setVisible(true);
        eaterB.setBackground(new Color(74, 192, 192));
        eaterB.setBorder(BorderFactory.createLineBorder(new Color(53, 98, 98), 4));
        eaterB.setText("EATER");
        eaterB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        eaterB.setForeground(Color.BLACK);
        eaterB.setFocusable(false);
        eaterB.addActionListener(this);

        nextB.setBounds(890, 470, 160, 80);
        nextB.setVisible(true);
        nextB.setBackground(new Color(74, 192, 192));
        nextB.setBorder(BorderFactory.createLineBorder(new Color(53, 98, 98), 4));
        nextB.setText("NEXT STEP");
        nextB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        nextB.setForeground(Color.BLACK);
        nextB.setFocusable(false);
        nextB.addActionListener(this);

        add(grid);
        add(logo);
        add(startB);
        add(stopB);
        add(clearB);
        add(menuB);
        add(gliderB);
        add(eaterB);
        add(nextB);
    }

    /**
     * This method stop, start, clear, render glider and eater when buttons are pressed.
     * It also switches frame to menu.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearB) {
            grid.clearGrid();
        }
        if (e.getSource() == startB) {
            grid.startTime();
        }
        if (e.getSource() == stopB) {
            grid.stopTime();
        }
        if (e.getSource() == menuB) {
            frameSwitcher.toMenu();
        }
        if (e.getSource() == gliderB) {
            grid.renderGlider();
        }
        if (e.getSource() == eaterB) {
            grid.renderEater();
        }
        if (e.getSource() == nextB) {
            grid.stopTime();
            grid.nextStep();
        }

    }
}