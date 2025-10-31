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
            c.playMusicPreset("spaceinvaders/resources/music/retro_vibe.wav");
        }));

        add(item("🚀 Sci-Fi Ambience", () -> {
            c.playMusicPreset("spaceinvaders/resources/music/scifi_ambience.wav");
        }));

        add(item("🔫 Battle Themes", () -> {
            c.playMusicPreset("spaceinvaders/resources/music/battle_theme.wav");
        }));

        addSeparator();

        add(item("🔊 Custom", () -> {
        }));

        addSeparator();
        add(item("⏹ Stop Music", () -> {
            c.stopMusic();
        }));

    }

    private JMenuItem item(String title, Runnable action) {
        var item = new JMenuItem(title);
        item.addActionListener((ActionEvent e) -> action.run());
        return item;
    }

    }
