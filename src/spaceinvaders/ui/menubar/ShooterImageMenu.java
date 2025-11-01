package spaceinvaders.ui.menubar;

import java.awt.event.ActionEvent;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

import spaceinvaders.controller.ImageTarget;
import spaceinvaders.controller.MenuController;

public class ShooterImageMenu extends JMenu {


    public ShooterImageMenu(MenuController c) {

        super("Shooter Image");

        add(item("🚀 SpaceShip", () -> {
            c.setImagePreset(ImageTarget.SHOOTER, "/spaceinvaders/resources/images/spaceship.png");
        }));

        add(item("🐉 Dragon", () -> {
            c.setImagePreset(ImageTarget.SHOOTER, "/spaceinvaders/resources/images/dragon.png");
        }));

        add(item("🤖 Optimus Prime", () -> {
            c.setImagePreset(ImageTarget.SHOOTER, "/spaceinvaders/resources/images/optimus_prime.png");
        }));

        addSeparator();

        add(item("Custom", () -> {
                c.setImageCustom(ImageTarget.SHOOTER);
        }));

    }

    private JMenuItem item(String title, Runnable action) {
        var item = new JMenuItem(title);
        item.addActionListener((ActionEvent e) -> action.run());
        return item;
    }
}
