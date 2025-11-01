package spaceinvaders.ui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import spaceinvaders.mediahandler.BackgroundAnimator;

public class PaintingActions {

    public PaintingActions() {

    }
    public void drawBackground(Graphics g, SpaceInvadersUI game, BackgroundAnimator bg) {
        if (bg == null || bg.getMode() == BackgroundAnimator.Mode.OFF) return;
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(new Color(255, 255, 255, 200));
        for (var s : bg.getStars()) {
            g.setColor(s.color);
            g.fillOval((int)s.x, (int)s.y, Math.round(s.sz), Math.round(s.sz));
        }
}

    public void drawShooter(Graphics g, SpaceInvadersUI game) {
        Image shooter_image = game.imageSelection.getShooterImage();
        int shooter_height = game.getShooterHeight();
        int shooter_width = game.getShooterWidth();
        int shooter_X_Coordinate = game.getShooter_X_Coordinate();
        int shooter_Y_Coordinate = game.getHeight() - shooter_height;

        g.drawImage(shooter_image, shooter_X_Coordinate, shooter_Y_Coordinate, shooter_width, shooter_height, game);

    }

    public void drawInvaders(Graphics g, java.util.List<SpaceInvadersUI.InvaderBox> invaderboxes, Image invaderboxImage,
            SpaceInvadersUI game) {
        for (SpaceInvadersUI.InvaderBox invaderbox : invaderboxes) {
            g.drawImage(invaderboxImage, invaderbox.x, invaderbox.y, invaderbox.size, invaderbox.size, game);
        }
    }

    public void drawBullets(Graphics g, java.util.List<SpaceInvadersUI.Bullet> bullets, SpaceInvadersUI game) {
        var style = game.getBulletStyle();
        if(style == null) {
            return;
        }
        switch(style.getKind()) {
            case TRIANGLE -> {
        g.setColor(Color.YELLOW);
        for (SpaceInvadersUI.Bullet bullet : bullets) {
            // Make the bullet into a triangle. Remember where the origin is on the game
            int[] xPoints = { bullet.x, bullet.x - 5, bullet.x + 5 };
            int[] yPoints = { bullet.y, bullet.y + 10, bullet.y + 10 };
            g.fillPolygon(xPoints, yPoints, 3);
        }
    }
            case CIRCLE -> {
        g.setColor(Color.YELLOW);
        for (SpaceInvadersUI.Bullet bullet : bullets) {
            g.fillOval(bullet.x - 5, bullet.y, 10, 10);
        }
    }
            case DIAMOND -> {
        g.setColor(Color.YELLOW);
        for (SpaceInvadersUI.Bullet bullet : bullets) {
            int[] xPoints = { bullet.x, bullet.x - 5, bullet.x, bullet.x + 5 };
            int[] yPoints = { bullet.y, bullet.y + 5, bullet.y + 10, bullet.y + 5 };
            g.fillPolygon(xPoints, yPoints, 4);
        }
    }
            case IMAGE -> {
        Image bulletImage = style.getImage();
        if(bulletImage == null) {
                 g.setColor(Color.YELLOW);
                for (var b : bullets) {
                    int[] x = { b.x, b.x - 5, b.x + 5 };
                    int[] y = { b.y, b.y + 10, b.y + 10 };
                    g.fillPolygon(x, y, 3);
                }
                return;
        }
           int w = 12, h = 12; // small image size
            for (var b : bullets) {
                g.drawImage(bulletImage, b.x - w/2, b.y - h/2, w, h, game);
        }
    }
        }
    }
}
