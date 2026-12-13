package kz.graphic.document.editor.core;

import kz.graphic.document.editor.render.ListWindow;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GlyphTest {

    private Row rowOf(String text) {
        Row row = new Row();
        row.moveTo(10, 10);
        for (char c : text.toCharArray()) {
            row.insert(new CharGlyph(c), row.childCount());
        }
        return row;
    }

    @Test
    void rowLaysOutChildrenLeftToRight() {
        Row row = rowOf("abc");

        assertEquals(3 * CharGlyph.CHAR_WIDTH, row.width());
        assertEquals(CharGlyph.CHAR_HEIGHT, row.height());
        assertEquals(10, row.child(0).x());
        assertEquals(10 + CharGlyph.CHAR_WIDTH, row.child(1).x());
        assertEquals(10 + 2 * CharGlyph.CHAR_WIDTH, row.child(2).x());
    }

    @Test
    void insertSetsParentAndRemoveClearsIt() {
        Row row = new Row();
        CharGlyph a = new CharGlyph('a');

        row.insert(a, 0);
        assertSame(row, a.parent());

        row.remove(a);
        assertNull(a.parent());
        assertEquals(0, row.childCount());
    }

    @Test
    void leafIgnoresChildOperations() {
        CharGlyph a = new CharGlyph('a');
        a.insert(new CharGlyph('b'), 0);

        assertNull(a.child(0));
    }

    @Test
    void intersectsUsesBounds() {
        Row row = rowOf("ab");

        assertTrue(row.intersects(new Point(15, 15)));
        assertFalse(row.intersects(new Point(500, 500)));
    }

    @Test
    void windowCollectsWhatWasDrawn() {
        ListWindow window = new ListWindow();
        rowOf("ab").draw(window);

        assertEquals(2, window.texts().size());
        assertEquals("a", window.texts().get(0).text());
        assertEquals("b", window.texts().get(1).text());
    }

    @Test
    void rowCanContainRow() {
        Row inner = rowOf("ab");
        Row outer = new Row();
        outer.moveTo(0, 0);
        outer.insert(new CharGlyph('x'), 0);
        outer.insert(inner, 1);

        ListWindow window = new ListWindow();
        outer.draw(window);

        // обращаемся к внешней строке так же, как к одиночному символу
        assertEquals(3 * CharGlyph.CHAR_WIDTH, outer.width());
        assertSame(outer, inner.parent());
        assertEquals(3, window.texts().size());
        assertEquals(CharGlyph.CHAR_WIDTH, inner.x());
    }
}
