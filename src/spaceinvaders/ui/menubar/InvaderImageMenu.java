package spaceinvaders.ui.menubar;

import java.awt.event.ActionEvent;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

import spaceinvaders.controller.ImageTarget;
import spaceinvaders.controller.MenuController;

public class InvaderImageMenu extends JMenu {

    
    public InvaderImageMenu(MenuController c) {
        super("Invader Image");

        add(item("🛸 UFO", () -> {
            c.setImagePreset(ImageTarget.INVADER, "/spaceinvaders/resources/images/ufo.png");
        }));

        add(item("😡 Angry Boss", () -> {
            c.setImagePreset(ImageTarget.INVADER, "/spaceinvaders/resources/images/angry.png");
        }));

        add(item("👾 Alien Invader", () -> {
            c.setImagePreset(ImageTarget.INVADER, "/spaceinvaders/resources/images/alien.png");
        }));

        addSeparator();

        add(item("Custom", () -> {
                c.setImageCustom(ImageTarget.INVADER);
        }));

    }

    private JMenuItem item(String title, Runnable action) {
        var item = new JMenuItem(title);
        item.addActionListener((ActionEvent e) -> action.run());
        return item;
    }


    }
