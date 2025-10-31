package spaceinvaders.ui.menubar;

import java.awt.event.ActionEvent;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

import spaceinvaders.controller.ImageTarget;
import spaceinvaders.controller.MenuController;

public class ShooterImageMenu extends JMenu {

    private MenuController c;

    public ShooterImageMenu(MenuController c) {

        super("Shooter Image");
        this.c =c;

        add(item("Smiley Face", () -> {
            c.setImagePreset(ImageTarget.SHOOTER, "/spaceinvaders/resources/images/ShooterImage.png");
        }));

        add(item("Dragon", () -> {
            c.setImagePreset(ImageTarget.SHOOTER, "/spaceinvaders/resources/images/dragon.webp");
        }));

        add(item("Wolf", () -> {
            c.setImagePreset(ImageTarget.SHOOTER, "/spaceinvaders/resources/images/wolf.webp");
        }));

        addSeparator();

        // add(item("Custom", () -> {
        //         // Trigger custom image selection via the controller
        // }));

    }

    private JMenuItem item(String title, Runnable action) {
        var item = new JMenuItem(title);
        item.addActionListener((ActionEvent e) -> action.run());
        return item;
    }
}
