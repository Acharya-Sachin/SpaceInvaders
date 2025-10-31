package spaceinvaders.ui.menubar;

import java.awt.event.ActionEvent;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

import spaceinvaders.controller.ImageTarget;
import spaceinvaders.controller.MenuController;

public class InvaderImageMenu extends JMenu {

    private MenuController c;
    
    public InvaderImageMenu(MenuController c) {
        super("Invader Image");
        this.c = c;

        add(item("Invader1", () -> {
            c.setImagePreset(ImageTarget.INVADER, "/spaceinvaders/resources/images/InvaderImage.png");
        }));

        add(item("Invader2", () -> {
            c.setImagePreset(ImageTarget.INVADER, "/spaceinvaders/resources/images/invader2.png");
        }));

        add(item("Invader3", () -> {
            c.setImagePreset(ImageTarget.INVADER, "/spaceinvaders/resources/images/invader3.png");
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
