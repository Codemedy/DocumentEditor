package kz.graphic.document.editor.core;

// The very main class for every other objects, classes
public abstract class Glyph {

    private Glyph parent;
    private int x;
    private int y;

    public abstract void draw(Window window);

    public abstract int width();

    public abstract int height();

    public Rect bounds() {
        return new Rect(x, y, width(), height());
    }

    public boolean intersects(Point point) {
        return bounds().contains(point);
    }

    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public void insert(Glyph glyph, int index) { }

    public void remove(Glyph glyph) { }

    public Glyph child(int index) { return null; }

    public Glyph parent() {
        return parent;
    }

    protected void setParent(Glyph parent) {
        this.parent = parent;
    }
}
