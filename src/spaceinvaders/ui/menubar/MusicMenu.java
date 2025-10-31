package spaceinvaders.ui.menubar;

import java.awt.event.ActionEvent;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

import spaceinvaders.controller.MenuController;

public class MusicMenu extends JMenu {

    private MenuController c;
            
    public MusicMenu(MenuController c) {
        super("🎶 Music Menu");
        this.c = c;

        add(item("🎮 Retro Vibe", () -> {
            
        }));

        add(item("🚀 Sci-Fi Ambience", () -> {
            
        }));

        add(item("🔫 Battle Themes", () -> {
            
        }));

        addSeparator();

        add(item("🔊 Custom", () -> {
               
        }));

    }

    private JMenuItem item(String title, Runnable action) {
        var item = new JMenuItem(title);
        item.addActionListener((ActionEvent e) -> action.run());
        return item;
    }

    }
