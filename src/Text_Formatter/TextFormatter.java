package Text_Formatter;

public class TextFormatter {
    private TextFormatterStrategy format;
    private String formattedText;

    public TextFormatter(TextFormatterStrategy strategy){
        this.format = strategy;
    }

    public String format(String doc){
        return format.format(doc);
    }

    public void setStrategy(TextFormatterStrategy strategy){
        this.format = strategy;
    }

    public String getStrategy(){
        String txt = format.toString().toLowerCase().strip();
        if(txt.contains("plain")){
            return "Plain";
        }
        if(txt.contains("html")){
            return "HTML";
        }
        if(txt.contains("markdown")){
            return "Markdown";
        }
        return "";
    }

    public void saveFormattedText(String doc){
        formattedText = format(doc);
    }

    public String getFormattedText(){
        return formattedText;
    }
}
