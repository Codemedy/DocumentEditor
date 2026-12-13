package kz.graphic.document.editor.core;

import java.util.ArrayList;
import java.util.List;

// Composite Glyph - a row string that may consist of shapes, characters and etc
public class Row extends Glyph {

    private final List<Glyph> children = new ArrayList<>();

    @Override
    public void insert(Glyph glyph, int index) {
        glyph.setParent(this);
        children.add(index, glyph);
        layout();
    }

    @Override
    public void remove(Glyph glyph) {
        if (children.remove(glyph)) {
            glyph.setParent(null);
            layout();
        }
    }

    @Override
    public Glyph child(int index) {
        return index >= 0 && index < children.size() ? children.get(index) : null;
    }

    public int childCount() {
        return children.size();
    }

    @Override
    public void moveTo(int x, int y) {
        super.moveTo(x, y);
        layout();
    }

    @Override
    public void draw(Window window) {
        for (Glyph child : children) {
            child.draw(window);
        }
    }

    @Override
    public int width() {
        return children.stream().mapToInt(Glyph::width).sum();
    }

    @Override
    public int height() {
        return children.stream().mapToInt(Glyph::height).max().orElse(0);
    }

    private void layout() {
        int cursor = x();
        for (Glyph child : children) {
            child.moveTo(cursor, y());
            cursor += child.width();
        }
    }
}
