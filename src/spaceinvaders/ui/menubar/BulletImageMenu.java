package spaceinvaders.ui.menubar;

import java.awt.event.ActionEvent;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

import spaceinvaders.controller.ImageTarget;
import spaceinvaders.controller.MenuController;

public class BulletImageMenu extends JMenu {

    private MenuController c;
    
    public BulletImageMenu(MenuController c) {
        super("Bullet Image");
        this.c = c;

        add(item("Triangle", () -> {
            c.setBulletKind(spaceinvaders.mediahandler.BulletStyle.Kind.TRIANGLE);
            
        }));

        add(item("Circle", () -> {
            c.setBulletKind(spaceinvaders.mediahandler.BulletStyle.Kind.CIRCLE);
        }));

        add(item("Diamond", () -> {
            c.setBulletKind(spaceinvaders.mediahandler.BulletStyle.Kind.DIAMOND);
        }));

        addSeparator();

        add(item("Custom", () -> {
                c.setImageCustom(ImageTarget.BULLET);
        }));

    }

    private JMenuItem item(String title, Runnable action) {
        var item = new JMenuItem(title);
        item.addActionListener((ActionEvent e) -> action.run());
        return item;
    }



    }