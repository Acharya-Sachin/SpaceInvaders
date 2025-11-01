package spaceinvaders.mediahandler;

import java.awt.Color;
import java.awt.Dimension;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;



public final class BackgroundAnimator {
    public enum Mode { OFF, CALM, PARALLAX, WARP }
    public static final class Star {
        public float x, y, sz, speed;
        public Color color;
        public Star(float x, float y, float sz, float speed, Color color) { this.x = x; this.y = y; this.sz = sz; this.speed = speed; this.color = color; }
    }

    private final Random rng = new Random();
    private final List<Star> stars = new ArrayList<>();
    private Dimension viewport = new Dimension(1200, 700);

    private Mode mode = Mode.CALM;
    private boolean linkedMusic = true;
    private int density = 80;      
    private float speedMul = 1.0f;
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);   

    public BackgroundAnimator(Dimension vp) { setViewport(vp); }

    public void setViewport(Dimension d) { this.viewport = d != null ? d : new Dimension(1200,700); rebuild(); }

    public void setMode(Mode m) { 
        Mode old = this.mode;
        if (m!=old){
            this.mode =m;
            rebuild();
            pcs.firePropertyChange("mode", old, m);
        } 
    }
    public Mode getMode() { return mode; }

    public void setLinkedMusic(boolean enabled) { linkedMusic = enabled; }
    public boolean isLinkedMusic() { return linkedMusic; }

    public List<Star> getStars() { return stars; } // renderer reads this

    public Color getBackgroundColor() {
    return switch (mode) {
        case CALM     -> new Color(10, 10, 25);        // dark navy
        case PARALLAX -> new Color(5, 5, 35);          // deep space blue-violet
        case WARP     -> new Color(20, 5, 0);          // warm amber-black
        default       -> Color.BLACK;
    };
}

    public void advance() {
        if (mode == Mode.OFF) return;
        final int w = viewport.width, h = viewport.height;
        for (Star s : stars) {
            s.y += s.speed * speedMul;
            if (mode == Mode.WARP) s.sz = Math.min(s.sz + 0.05f, 3.0f);
            if (mode == Mode.PARALLAX) s.sz = Math.min(s.sz+0.5f,4.0f); //twinkle
            if (s.y > h) { // recycle to top
                s.x = rng.nextInt(w);
                s.y = -rng.nextInt(20);
                resetStar(s,mode);
            }
        }
    }
     private void rebuild() {
        stars.clear();
        if (mode == Mode.OFF) return;

        final int w = viewport.width, h = viewport.height;
        
        int count = switch (mode) {
            case CALM      -> density;
            case PARALLAX  -> density * 3;
            case WARP      -> density * 5; // fewer but faster/clearer
            default        -> 0;
        };

        for (int i = 0; i < count; i++) {
            float x = rng.nextInt(w);
            float y = rng.nextInt(h);
            float layerSpeed = 1f;
            if (mode == Mode.PARALLAX) {
                if (i % 3 == 0) layerSpeed = 0.4f;   // back layer: slow
                else if (i % 3 == 1) layerSpeed = 1.0f;  // middle
                else layerSpeed = 2.0f;  // front: faster
        }
            Star s = (createStar(x, y, mode));
            s.speed*= layerSpeed;
            stars.add(s);
        }
    }

    private Star createStar(float x, float y, Mode m) {
        float base = baseSpeedForMode(m);
        float sz, speed; Color color;

        switch (m) {
            case CALM -> {
                sz = 1.0f + rng.nextFloat() * 1.0f;
                speed = base * (0.6f + rng.nextFloat());
                color = new Color(200, 220, 255); // faint blue
            }
            case PARALLAX -> {
                sz = 0.8f + rng.nextFloat() * 1.8f;
                speed = base * (0.8f + rng.nextFloat() * 2.0f);
                color = rng.nextBoolean() ?
                        new Color(200, 150, 255) : new Color(120, 160, 255); // bluish tone
            }
            case WARP -> {
                sz = 1.0f + rng.nextFloat() * 1.5f;
                speed = base * (1.8f + rng.nextFloat() * 1.5f);
                color = rng.nextBoolean() ?
                        new Color(255, 200, 100) : new Color(255, 255, 180); // warm yellow streaks
            }
            default -> {
                sz = 1f; speed = 0f; color = Color.WHITE;
            }
        }
        return new Star(x, y, sz, speed, color);
    }

    private void resetStar(Star s, Mode m) {
        float base = baseSpeedForMode(m);
        s.sz = switch (m) {
            case CALM     -> 1.0f + rng.nextFloat();
            case PARALLAX -> 0.8f + rng.nextFloat() * 1.8f;
            case WARP     -> 1.0f + rng.nextFloat() * 1.5f;
            default       -> 1.0f;
        };
        s.speed = base * (0.6f + rng.nextFloat());
        s.color = switch (m) {
            case PARALLAX -> new Color(150 + rng.nextInt(100), 180 + rng.nextInt(60), 255);
            case WARP     -> new Color(255, 230 - rng.nextInt(80), 120 + rng.nextInt(80));
            default       -> Color.WHITE;
        };
    }


    private float baseSpeedForMode(Mode m) {
        return switch (m) {
            case CALM     -> 0.8f;
            case PARALLAX -> 0.5f;
            case WARP     -> 2.0f;
            default       -> 0.8f;
        };
    }

    public void addPropertyChangeListener(PropertyChangeListener l) { 
        pcs.addPropertyChangeListener(l); 
    }
    
    public void removePropertyChangeListener(PropertyChangeListener l) { 
        pcs.removePropertyChangeListener(l); 
    }
}
