package Text_Formatter;

public class PlainText implements TextFormatterStrategy{

    @Override
    public String format(String doc) {
        return doc;
    }
}
