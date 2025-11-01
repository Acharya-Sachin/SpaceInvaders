package spaceinvaders.ui.menubar;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenu;
import javax.swing.JRadioButtonMenuItem;

import spaceinvaders.controller.MenuController;
import spaceinvaders.mediahandler.BackgroundAnimator;
import spaceinvaders.mediahandler.BackgroundAnimator.Mode;

public final class BackgroundMenu extends JMenu {
    private final MenuController c;
    private final JCheckBoxMenuItem linkMusic = new JCheckBoxMenuItem("Link music to background", true);

    public BackgroundMenu(MenuController controller) {
        super("Background");
        this.c = controller;

        var group = new ButtonGroup();
        
        addMode(group, "Calm",     BackgroundAnimator.Mode.CALM);
        addMode(group, "Parallax", BackgroundAnimator.Mode.PARALLAX);
        addMode(group, "Warp",     BackgroundAnimator.Mode.WARP);

        addSeparator();
        addMode(group, "Off",      BackgroundAnimator.Mode.OFF);

        c.setBackgroundMode(Mode.CALM);
    
        linkMusic.addActionListener(e -> c.setBackgroundLinkedMusicEnabled(linkMusic.isSelected()));
        add(linkMusic);
    }

    private void addMode(ButtonGroup g, String label, BackgroundAnimator.Mode m) {
        var item = new JRadioButtonMenuItem(new AbstractAction(label) {
            @Override public void actionPerformed(ActionEvent e) { c.setBackgroundMode(m); }
        });
        if (m == BackgroundAnimator.Mode.CALM) item.setSelected(true);
        g.add(item); add(item);
    }
}