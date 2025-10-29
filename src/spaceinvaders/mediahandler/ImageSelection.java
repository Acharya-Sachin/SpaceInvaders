package spaceinvaders.mediahandler;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import javax.imageio.ImageIO;
import javax.swing.JOptionPane;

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
        shooterImage = loadImage("shooter", "/spaceinvaders/resources/images/ShooterImage.png");
        invaderImage = loadImage("invader", "/spaceinvaders/resources/images/InvaderImage.png");
    }

    private static Image loadImage(String imageType, String defaultResourcePath) {
        String imageUrl = JOptionPane.showInputDialog(null,
                "Enter URL for " + imageType + " image (or leave blank for default):");

        // Need to handle case where url is not an image, ie a png or jpeg.
        if (imageUrl != null && !imageUrl.isEmpty()) {
            try {
                URI uri = new URI(imageUrl);
                return ImageIO.read(uri.toURL());
            } catch (IllegalArgumentException e) {
                GameExceptions.showErrorDialog(
                        "Illegal Argument " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (URISyntaxException e) {
                GameExceptions.showErrorDialog(
                        "URL Syntax error for " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (MalformedURLException e) {
                GameExceptions.showErrorDialog(
                        "Malformed URL for " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (IOException e) {
                GameExceptions.showErrorDialog(
                        "Failed to load " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            }
        }

        // If no URL is provided or URL fails, load the default resource
        try {
            var url = ImageSelection.class.getResource(defaultResourcePath);
            if (url != null) {
                var img = ImageIO.read(url);
                if (img != null) {
                    return img;
                }
            }
        } catch (IOException ignored) {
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

}
