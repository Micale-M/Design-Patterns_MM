package Text_Formatter;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class TextFormatterTest {
    TextFormatter f;
    String text = "Hello Everyone";

    @BeforeEach
    void start() {
        f = new TextFormatter(new PlainText());
    }

    @org.junit.jupiter.api.Test
    void saveANDgetFormattedText() {
        String plain = f.format(text);
        assertEquals(text, plain);

        f.setStrategy(new HTMLText());
        String html = f.format(text);
        assertEquals("<html><body><p>" + text + "<p><body><html>", html);

        f.setStrategy(new MarkdownText());
        String mark = f.format(text);
        assertEquals("**" + text + "**", mark);
    }

    @org.junit.jupiter.api.Test
    void setANDgetStrategy() {
        f.setStrategy(new HTMLText());
        assertEquals("HTML", f.getStrategy());

        f.setStrategy(new PlainText());
        assertEquals("Plain", f.getStrategy());

        f.setStrategy(new MarkdownText());
        assertEquals("Markdown", f.getStrategy());
    }
}

