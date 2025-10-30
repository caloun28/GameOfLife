package frames;

import javax.swing.*;

/**
 * Class for switching between frames
 */
public class FrameSwitcher{
    JFrame thisFrame;
    FrameState frameState;
    GameFrame mainFrame;
    RulesFrame rulesFrame;
    MenuFrame menuFrame;

    public FrameSwitcher() {
        mainFrame = new GameFrame(this);
        rulesFrame = new RulesFrame(this);
        menuFrame = new MenuFrame(this);


        frameState = FrameState.MENU;
        thisFrame = menuFrame;
    }

    /**
     * If this frame isn't menu, it switches to menu.
     * It sets the frame state to menu.
     */
    public void toMenu() {
        if (thisFrame != menuFrame) {
            menuFrame.setVisible(true);
            thisFrame.dispose();
            thisFrame = menuFrame;
            frameState = FrameState.MENU;
        }
    }

    /**
     * If this frame isn't game frame, then it switches to game frame.
     * It sets the frame state to frame.
     */
    public void toGame() {
        if (thisFrame != mainFrame) {
            mainFrame.setVisible(true);
            thisFrame.dispose();
            thisFrame = mainFrame;
            frameState = FrameState.GAME;
        }
    }

    /**
     * If this frame isn't rules, it switches to rules frame.
     * It sets the frame state to rules frame.
     */
    public void toRules() {
        if (thisFrame != rulesFrame) {
            rulesFrame.setVisible(true);
            thisFrame.dispose();
            thisFrame = rulesFrame;
            frameState = FrameState.RULES;
        }
    }
}