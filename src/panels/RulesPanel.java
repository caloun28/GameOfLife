package panels;

import frames.FrameSwitcher;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Panel for rules of the game.
 */
public class RulesPanel extends JPanel implements ActionListener {
    JTextArea rulesPane = new JTextArea();

    ImageIcon backroundPic = new ImageIcon("RulesBackround.png");
    JLabel backround = new JLabel();

    JButton menuB = new JButton();
    FrameSwitcher frameSwitcher;

    public RulesPanel(FrameSwitcher frameSwitcher) throws IOException {
        this.frameSwitcher = frameSwitcher;
        setBounds(0, 0, 1280, 720);
        setLayout(null);


        rulesPane.setFont(new Font("SEGOE UI", Font.BOLD, 24));
        rulesPane.setForeground(new Color(0, 0, 0));
        rulesPane.setBackground(new Color(255, 255, 255,255));
        rulesPane.setBounds(448, 196, 448, 368);
        rulesPane.setBorder(BorderFactory.createLineBorder(new Color(126, 126, 126), 2));
        rulesPane.setEditable(false);
        rulesPane.setHighlighter(null);

        backround.setIcon(backroundPic);
        backround.setOpaque(true);
        backround.setBounds(0,0,1280,720);



        menuB.setBounds(448, 598, 448, 66);
        menuB.setVisible(true);
        menuB.setBackground(Color.WHITE);
        menuB.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        menuB.setText("MENU");
        menuB.setFont(new Font("SEGOE UI", Font.PLAIN, 30));
        menuB.setForeground(Color.BLACK);
        menuB.setFocusable(false);
        menuB.addActionListener(this);

        try (BufferedReader br = new BufferedReader(new FileReader("Rules.txt"))) {
            String line;
            StringBuilder text = new StringBuilder();
            while ((line = br.readLine()) != null) {

                text.append(line).append("\n");
            }
            rulesPane.setText(text.toString());
        } catch (IOException e) {
            throw new IOException("Couldn't find Rules.txt file");
        }




        add(menuB);
        add(rulesPane);
        add(backround);

        setVisible(true);
    }

    /**
     * When the button menuB is pressed, method toMenu() is activated.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == menuB) {
            frameSwitcher.toMenu();
        }
    }
}