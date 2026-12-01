package Text_Formatter;

public class HTMLText implements TextFormatterStrategy{
    @Override
    public String format(String doc) {
        return "<html><body><p>" + doc + "<p><body><html>";
    }
}
