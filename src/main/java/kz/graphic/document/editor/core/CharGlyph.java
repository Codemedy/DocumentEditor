package kz.graphic.document.editor.core;

// Leaf Glyph, for the single characters
public class CharGlyph extends Glyph {

    public static final int CHAR_WIDTH = 10;
    public static final int CHAR_HEIGHT = 18;
    private static final int BASELINE = 14;

    private final char value;

    public CharGlyph(char value) {
        this.value = value;
    }

    public char value() {
        return value;
    }

    @Override
    public void draw(Window window) {
        window.drawText(String.valueOf(value), x(), y() + BASELINE);
    }

    @Override
    public int width() {
        return CHAR_WIDTH;
    }

    @Override
    public int height() {
        return CHAR_HEIGHT;
    }
}
