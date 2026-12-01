package Text_Formatter;

public class MarkdownText implements TextFormatterStrategy {
    @Override
    public String format(String doc) {
        return "**" + doc + "**";
    }
}
