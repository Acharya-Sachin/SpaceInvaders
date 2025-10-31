package spaceinvaders.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import spaceinvaders.ui.SpaceInvadersUI;

public class ShootingController {
    private final SpaceInvadersUI game;
    private final Timer fireTimer;
    private boolean firing = false;

    // Fire every 120 ms (≈8.3 bullets/sec).
    public ShootingController(SpaceInvadersUI game) {
        this.game = game;
        this.fireTimer = new Timer(120, new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { spawnBullet(); }
        });
        this.fireTimer.setInitialDelay(0); // immediate first shot
    }

    public void startFiring() {
        if (firing) return;      // guard against key auto-repeat
        firing = true;
        fireTimer.start();
        spawnBullet();           // shoot instantly once
    }

    public void stopFiring() {
        firing = false;
        fireTimer.stop();
    }

    private void spawnBullet() {
        // Read the CURRENT shooter position each time (works while moving or stopped)
        int x = game.getShooter_X_Coordinate();
        int w = game.getShooterWidth();
        int h = game.getShooterHeight();
        game.bullets.add(game.new Bullet(x + w / 2, game.getHeight() - h));
        // repaint driven by SpaceInvadersUI timer
    }
}
