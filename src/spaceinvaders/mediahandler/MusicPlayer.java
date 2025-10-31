package spaceinvaders.mediahandler;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import spaceinvaders.GameExceptions;

public class MusicPlayer {
    private Clip clip;

    public void playResourceLoop(String resourcePath) {
        stop();
        try {
            if (!resourcePath.toLowerCase().endsWith(".wav")) {
                GameExceptions.showErrorDialog("Unsupported music format: " + resourcePath);
                return;
            }
            URL url = MusicPlayer.class.getResource(resourcePath.startsWith("/") ? resourcePath : "/" + resourcePath);
            if (url == null) {
                GameExceptions.showErrorDialog("Music resource not found: " + resourcePath);
                return;
            }   
            try{
                AudioInputStream ais = AudioSystem.getAudioInputStream(url);
                clip = AudioSystem.getClip();
                clip.open(ais);
                clip.setFramePosition(0);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
                clip.start();
            } catch (UnsupportedAudioFileException e) {
                GameExceptions.showErrorDialog("Unsupported audio file: " + e.getMessage());
                stop();
            }
        } catch (LineUnavailableException | IOException e) {
            GameExceptions.showErrorDialog("Music error (resource): " + e.getMessage());
            stop();
        }
    }

    public void playFileLoop(File file) {
        stop();
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(file);
            clip = AudioSystem.getClip();
            clip.open(ais);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
            GameExceptions.showErrorDialog("Music error (file): " + e.getMessage());
            stop();
        }
    }

    public void playUrlLoop(String urlString) {
        stop();
        try (BufferedInputStream bin = new BufferedInputStream(new URL(urlString).openStream())) {
            AudioInputStream ais = AudioSystem.getAudioInputStream(bin);
            clip = AudioSystem.getClip();
            clip.open(ais);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
            GameExceptions.showErrorDialog("Music error (URL): " + e.getMessage());
            stop();
        }
    }

    public void stop() {
        if (clip != null) {
            try { clip.stop(); } catch (Exception ignored) {}
            try { clip.close(); } catch (Exception ignored) {}
            clip = null;
        }
    }
}
