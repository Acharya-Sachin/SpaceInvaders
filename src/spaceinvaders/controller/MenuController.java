package spaceinvaders.controller;

import java.awt.Image;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import spaceinvaders.GameExceptions;
import spaceinvaders.mediahandler.BackgroundAnimator;
import spaceinvaders.mediahandler.BulletStyle;
import spaceinvaders.mediahandler.ImageSelection;
import spaceinvaders.mediahandler.MusicPlayer;
import spaceinvaders.ui.SpaceInvadersUI;

public class MenuController {

    private final SpaceInvadersUI game;
    private final MusicPlayer music = new MusicPlayer();

    public MenuController(SpaceInvadersUI game) {
        this.game = game;

        var animator = game.getBackgroundAnimator();

        animator.addPropertyChangeListener(evt ->{
            if ("mode".equals(evt.getPropertyName())) {
                if (animator.isLinkedMusic()) {
                    BackgroundAnimator.Mode newMode = (BackgroundAnimator.Mode) evt.getNewValue();
                    syncMusicForMode(newMode);
        }
    }});
     if (animator.isLinkedMusic()) {
        syncMusicForMode(animator.getMode());
    }
    }

    public void setImagePreset(ImageTarget target, String resourcepath) {
        Image img = ImageSelection.loadImageFromResource(resourcepath);
         if(img == null){
             GameExceptions.showErrorDialog("Image not found");
        }
        else if (img != null){
            applyImage(target,img);
        }
    }

    public void setImageCustom(ImageTarget target) {
    String[] opts = { "Pick File…", "Enter URL…" };
    int choice = JOptionPane.showOptionDialog(
            null, "Choose image source:", "Custom Image",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, opts, opts[0]);

    if (choice == 0) {
        setImageFromFile(target);
    } else if (choice == 1) {
        setImageFromURL(target);
    }
}

    public void setImageFromURL(ImageTarget target) {
        String url = JOptionPane.showInputDialog(null, "Enter image URL (http/https):");
        if(url == null || url.isBlank()){
             GameExceptions.showErrorDialog("Please enter a URL.");
        }
        else if (url != null && !url.isBlank()) {
            Image img = ImageSelection.loadImageFromURL(url.trim());
            if (img != null) applyImage(target, img);
        }
        
    }

    public void setImageFromFile(ImageTarget target) {

         var file = new JFileChooser();
        if (file.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            Image img = ImageSelection.loadImageFromFile(file.getSelectedFile());
            if (img != null) applyImage(target, img);
        }
        
    }

    public void setBulletKind(BulletStyle.Kind kind) {
        game.setBulletStyle(new BulletStyle(kind));
    }

    private void applyImage(ImageTarget target, Image img) {
        switch (target) {
            case SHOOTER:
                game.imageSelection_setShooterImage(img);
                break;
            case INVADER:
                game.imageSelection_setInvaderImage(img);
                break;
            case BULLET:
                game.setBulletStyle(new BulletStyle(img));
                break;
            default:
                throw new IllegalArgumentException("Unknown ImageTarget: " + target);
        }
    }

    public void playMusicPreset(String resourcePath) { // code to play preset music
        music.playResourceLoop(resourcePath);
    }

    public void playMusicFromFile() { // code to play music from file
        var fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            music.playFileLoop(fileChooser.getSelectedFile());
        }
    }

    public void playMusicFromURL() { // code to play music from URL
        String url = JOptionPane.showInputDialog(null, "Enter music URL (http/https):");
        if (url != null && !url.isBlank()) {
            music.playUrlLoop(url.trim());
        }
    }
    
    public void stopMusic() { // code to stop music
        music.stop();
        }

    public void setBackgroundMode(BackgroundAnimator.Mode mode) {
        game.getBackgroundAnimator().setMode(mode);
    }

    private void syncMusicForMode(BackgroundAnimator.Mode mode) {
        switch (mode) {
            case CALM     -> playMusicPreset("/spaceinvaders/resources/music/scifi_ambience.wav");
            case PARALLAX -> playMusicPreset("/spaceinvaders/resources/music/retro_vibe.wav");
            case WARP     -> playMusicPreset("/spaceinvaders/resources/music/battle_theme.wav");
            case OFF      -> stopMusic();
        }
    }

    public void setBackgroundLinkedMusicEnabled(boolean enabled) {
        game.getBackgroundAnimator().setLinkedMusic(enabled);
        if (!enabled) return;
         syncMusicForMode(game.getBackgroundAnimator().getMode());
    }
    
}
