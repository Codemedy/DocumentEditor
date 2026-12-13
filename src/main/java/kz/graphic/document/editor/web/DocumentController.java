package kz.graphic.document.editor.web;

import kz.graphic.document.editor.core.CharGlyph;
import kz.graphic.document.editor.core.Row;
import kz.graphic.document.editor.render.ListWindow;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DocumentController {

    @GetMapping("/")
    public String show(Model model) {
        Row row = new Row();
        row.moveTo(10, 10);
        for (char c : "Привет, Glyph!".toCharArray()) {
            row.insert(new CharGlyph(c), row.childCount());
        }

        ListWindow window = new ListWindow();
        row.draw(window);

        model.addAttribute("texts", window.texts());
        return "document";
    }
}
