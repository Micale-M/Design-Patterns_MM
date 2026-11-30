package Text_Formatter;

import javax.swing.*;
import java.awt.*;

public class TextFormatter_UI extends JFrame {
    private final TextFormatter formatter;
    private String txt;

    public TextFormatter_UI() {
        formatter = new TextFormatter(new PlainText());
        setTitle("Text Formatter\n Current Format: " + formatter.getStrategy());
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel label = new JLabel("", SwingConstants.CENTER);
        label.setFont(new Font("Times New Roman", Font.BOLD, 50));
        add(label, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new GridLayout(0, 3, 10, 10));
        JButton previewButton = new JButton("Preview");
        JButton saveButton = new JButton("Save");
        JButton changeButton = new JButton("Change Style");
        buttonPanel.add(previewButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(changeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        //Buttons
        previewButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter text:");
            if(!input.isBlank()){
                JOptionPane.showMessageDialog(this, formatter.format(input));
                txt = input;
            } else {
                JOptionPane.showMessageDialog(this, "Please enter some text.");
            }
        });
        saveButton.addActionListener(e -> {
            if(txt == null || txt.isBlank()){
                JOptionPane.showMessageDialog(this, "No text saved.");
            } else{
                formatter.saveFormattedText(txt);
                label.setText(formatter.getFormattedText());
            }
        });
        changeButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter format:");
            input = input.toLowerCase().strip();
            boolean msg = true;
            if(input.contains("plain")){
                formatter.setStrategy(new PlainText());
                setTitle("Text Formatter\n Current Format: " + formatter.getStrategy());
                msg = false;
            }
            if(input.contains("html")){
                formatter.setStrategy(new HTMLText());
                setTitle("Text Formatter\n Current Format: " + formatter.getStrategy());
                msg = false;
            }
            if(input.contains("markdown")){
                formatter.setStrategy(new MarkdownText());
                setTitle("Text Formatter\n Current Format: " + formatter.getStrategy());
                msg = false;
            }
            if(msg == true) {
                JOptionPane.showMessageDialog(this, "Please enter a valid format(Plain, HTML, Markdown.)");
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TextFormatter_UI());
    }
}
