package spaceinvaders.mediahandler;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import javax.imageio.ImageIO;

import spaceinvaders.GameExceptions;

public class ImageSelection {
    private Image shooterImage;
    private Image invaderImage;

    public Image getShooterImage() {
        return shooterImage;
    }

    public Image getInvaderImage() {
        return invaderImage;
    }

    public void setGameImages() {
        shooterImage = loadImage("shooter", "/spaceinvaders/resources/images/spaceship.png");
        invaderImage = loadImage("invader", "/spaceinvaders/resources/images/ufo.png");
    }

    public void overrideShooter(Image img) {
        this.shooterImage = img;
    }

    public void overrideInvader(Image img) {
        this.invaderImage = img;
    }

    public static Image loadImage(String imageType, String defaultResourcePath) {
        // If no URL is provided or URL fails, load the default resource
        try {
            var url = ImageSelection.class.getResource(defaultResourcePath);
            if (url != null) {
                var img = ImageIO.read(url);
                if (img != null) {
                    return img;
                }
            }
        } catch (IOException ignored) {  //file fall back for loading the image if resource cant load
                try {
                    File f = new File("src" + defaultResourcePath);
                    if (!f.exists()){
                        GameExceptions.showErrorDialog("File not found: " + f.getPath()); }
                    var img = ImageIO.read(f);
                    if (img == null) { GameExceptions.showErrorDialog("Not an image: " + f.getPath()); }
                    return img;
                } catch (IOException e) {
                    GameExceptions.showErrorDialog("Failed to load default " + imageType + " image: " + e.getMessage());
                } 
            }
        return null;
}

 public static Image loadImageFromResource(String resourcePath) {
    try {
            var url = ImageSelection.class.getResource(resourcePath);
            if (url != null) {
                var img = ImageIO.read(url);
                if (img != null) {
                    return img;
                }
            }
        } catch (IOException ignored) {
                try {
                    File f = new File("src" + resourcePath);
                    if (!f.exists()){
                        GameExceptions.showErrorDialog("File not found: " + f.getPath()); }
                    var img = ImageIO.read(f);
                    if (img == null) { GameExceptions.showErrorDialog("Not an image: " + f.getPath()); }
                    return img;
                } catch (IOException e) {
                    GameExceptions.showErrorDialog("Failed to load preset " + " image: " + e.getMessage());
                } 
            }
        return null;
   
    }

 public static Image loadImageFromFile(File file) {
        try {
            var img = ImageIO.read(file);
            if (img == null) throw new IOException("Not an image: " + file.getName());
            return img;
        } catch (IOException e) {
            GameExceptions.showErrorDialog("File load error: " + e.getMessage());
            return null;
        }
    }

 public static Image loadImageFromURL(String rawUrl) {
        try {
            URI uri = new URI(rawUrl);
          // does NOT accept file paths
        if (!(rawUrl.startsWith("http://") || rawUrl.startsWith("https://"))){
                GameExceptions.showErrorDialog("URL must start with http:// or https://");
            return null;
        }
        var img = ImageIO.read(uri.toURL());
            if (img == null) throw new IOException("URL reachable but not an image.");
            return img;
        } catch (URISyntaxException | MalformedURLException e) {
            GameExceptions.showErrorDialog("Bad URL: " + e.getMessage());
        } catch (IOException e) {
            GameExceptions.showErrorDialog("URL load error: " + e.getMessage());
        }
        return null;
    }
}
