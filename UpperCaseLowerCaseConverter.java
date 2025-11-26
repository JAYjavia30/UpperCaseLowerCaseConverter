import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class  UpperCaseLowerCaseConverter extends JFrame implements ActionListener {
    private JTextArea inputArea;
    private JTextArea outputArea;
    private JButton toUpperButton;
    private JButton toLowerButton;
    private JButton clearButton;

    public UpperCaseLowerCaseConverter() {
        super("Upper/Lower Case Converter");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));


        Font inputFont = new Font("Aptos", Font.BOLD, 16);
        Font outputFont = new Font("Times New Roman", Font.BOLD, 12);
        Font buttonFont = new Font("Arial", Font.BOLD, 16);


        inputArea = new JTextArea("Type your text here.", 8, 10);
        inputArea.setFont(inputFont);
        inputArea.setBackground(new Color(255, 255, 0));
        inputArea.setForeground(new Color(60, 30, 1));

        outputArea = new JTextArea("Converted text will appear here!",10,10);
        outputArea. setEditable(false);
        outputArea.setBackground(new Color(135, 206, 235));
        outputArea.setForeground(new Color(0, 20, 80));

        JScrollPane inputScroll = new JScrollPane(inputArea);
        JScrollPane outputScroll = new JScrollPane(outputArea);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 10,10));
        textPanel.add(inputScroll);
        textPanel.add(outputScroll);

        toUpperButton = new JButton("Convert to Uppercase");
       toLowerButton = new JButton("Convert to Lowercase");
       clearButton = new JButton("Clear");

       toUpperButton.setFont(buttonFont);
       toLowerButton.setFont(buttonFont);
       clearButton.setFont(buttonFont);

       toUpperButton.setBackground(new Color(70, 100, 180));
       toUpperButton.setForeground(Color.BLACK);

       toLowerButton.setBackground(new Color(46, 140, 87));
       toLowerButton.setForeground(Color.BLACK);

       clearButton.setBackground(new Color(160,40,34));
       clearButton.setForeground(Color.BLACK);

       toUpperButton.addActionListener(this);
       toLowerButton.addActionListener(this);
       clearButton.addActionListener(this);

       JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,20,10));
       buttonPanel.add(toUpperButton);
       buttonPanel.add(toLowerButton);
       buttonPanel.add(clearButton);

       add(textPanel,BorderLayout.CENTER);
       add(buttonPanel,BorderLayout.SOUTH);

        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == toUpperButton) {
            String inputText = inputArea.getText();
            String convertedText = inputText.toUpperCase();
            outputArea.setText(convertedText);
        } else if (src == toLowerButton) {
            String inputText = inputArea.getText();
            String convertedText = inputText.toLowerCase();
            outputArea.setText(convertedText);
        } else if (src == clearButton) {
            inputArea.setText("");
            outputArea.setText("");
            inputArea.requestFocusInWindow();
        }
    }


        public static void main (String[] args){
            SwingUtilities.invokeLater(() -> {
                UpperCaseLowerCaseConverter converter = new UpperCaseLowerCaseConverter();
                converter.setVisible(true);
            });
        }

    }

