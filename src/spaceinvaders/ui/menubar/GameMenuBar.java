package spaceinvaders.ui.menubar;

import javax.swing.JMenuBar;

import spaceinvaders.controller.MenuController;;

public class GameMenuBar extends JMenuBar {

    public GameMenuBar(MenuController c) {
        
        add(new ShooterImageMenu());
        add(new InvaderImageMenu());
        add(new BulletImageMenu());
        add(new MusicMenu());
    }
    
}
