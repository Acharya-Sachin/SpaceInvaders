package spaceinvaders.ui.menubar;

import javax.swing.JMenuBar;

public class GameMenuBar extends JMenuBar {

    public GameMenuBar() {
        
        add(new ShooterImageMenu());
        add(new InvaderImageMenu());
        add(new BulletImageMenu());
        add(new MusicMenu());
    }
    
}
