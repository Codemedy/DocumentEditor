package kz.graphic.document.editor.core;

public record Rect(int x, int y, int width, int height) {

    public boolean contains(Point p) {
        return p.x() >= x && p.x() < x + width
                && p.y() >= y && p.y() < y + height;
    }
}
