package spaceinvaders;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import spaceinvaders.ui.SpaceInvadersUI;
import spaceinvaders.ui.menubar.GameMenuBar;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Space Invaders with Images");
            SpaceInvadersUI game = new SpaceInvadersUI();
            var controller = new spaceinvaders.controller.MenuController(game);
            frame.setJMenuBar(new spaceinvaders.ui.menubar.GameMenuBar(controller));
            frame.setJMenuBar(new GameMenuBar(controller));
            frame.add(game);
            frame.setSize(600, 700);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
