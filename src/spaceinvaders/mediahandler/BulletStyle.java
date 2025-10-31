package spaceinvaders.mediahandler;

import java.awt.Image;

public class BulletStyle {
    public enum Kind { TRIANGLE, CIRCLE, DIAMOND, IMAGE }

    private final Kind kind;
    private final Image image; // only used when kind == IMAGE

    public BulletStyle(Kind kind) { this.kind = kind; this.image = null; }
    public BulletStyle(Image image) { this.kind = Kind.IMAGE; this.image = image; }

    public Kind getKind() { return kind; }
    public Image getImage() { return image; }
}
