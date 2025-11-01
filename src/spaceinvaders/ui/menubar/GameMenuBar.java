package spaceinvaders.ui.menubar;

import javax.swing.JMenuBar;

import spaceinvaders.controller.MenuController;

public class GameMenuBar extends JMenuBar {

    public GameMenuBar(MenuController c) {
        add(new ShooterImageMenu(c));
        add(new InvaderImageMenu(c));
        add(new BulletImageMenu(c));
        add(new MusicMenu(c));
        add(new BackgroundMenu(c));
    }
    
}
