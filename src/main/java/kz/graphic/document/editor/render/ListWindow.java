package kz.graphic.document.editor.render;

import kz.graphic.document.editor.core.Window;

import java.util.ArrayList;
import java.util.List;

/**
 * Window, который просто запоминает, что в него нарисовали.
 * Как показать это на странице, решает шаблон, а не Java-код.
 */
public class ListWindow implements Window {

    public record TextItem(String text, int x, int y) {
    }

    private final List<TextItem> texts = new ArrayList<>();

    @Override
    public void drawText(String text, int x, int y) {
        texts.add(new TextItem(text, x, y));
    }

    public List<TextItem> texts() {
        return texts;
    }
}
