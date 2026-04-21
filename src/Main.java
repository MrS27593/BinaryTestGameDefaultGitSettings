import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;
import static java.awt.SystemColor.text;
public class Main {
    static byte numericSystemFrom;
    static byte numericSystemTo;
    static String convertedFromAsString;
    static int tmp;
    public static void main(String[] args) {
        JFrame jFrame = new JFrame("BinaryTest");
        jFrame.setBackground(new Color(255,255,30,255));
        jFrame.setSize(Toolkit.getDefaultToolkit().getScreenSize());
        jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        jFrame.getAccessibleContext();
        jFrame.setLayout(null);
        JLabel jLabel =  new JLabel("Conversion To");
        FontMetrics fontMetrics = jLabel.getFontMetrics(jLabel.getFont());
        jLabel.setVisible(true);
        jLabel.setBackground(Color.BLUE);
        int x = (int) (Toolkit.getDefaultToolkit().getScreenSize().getWidth()/2);
        int y = (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight()/2;
        jLabel.setBounds( x-400,y-600,fontMetrics.stringWidth(jLabel.getText())+10,fontMetrics.getHeight());
        jLabel.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
        jFrame.add(jLabel,BorderLayout.CENTER);
        JLabel jLabel1 = new JLabel("Conversion To");
        FontMetrics fontMetrics1 = jLabel1.getFontMetrics(jLabel1.getFont());
        jLabel1.setVisible(true);
        jLabel1.setBackground(Color.CYAN);
        jLabel1.setBounds(x+400,y-600,fontMetrics1.stringWidth(jLabel1.getText()+10),fontMetrics1.getHeight());
        jLabel1.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
        jFrame.add(jLabel1,BorderLayout.CENTER);
        JLabel jLabel2 = new JLabel("Points:");
         fontMetrics1 = jLabel2.getFontMetrics(jLabel2.getFont());
        jLabel2.setBackground(Color.CYAN);
        int weight = fontMetrics1.stringWidth(jLabel2.getText())+10;
        int height = fontMetrics1.getHeight();
        jLabel2.setVisible(true);
        jLabel2.setBounds(x,y-600,weight,height);
        jLabel2.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
        jFrame.add(jLabel2,BorderLayout.CENTER);
        JLabel jLabel3 = new JLabel("    ");
        fontMetrics1 = jLabel3.getFontMetrics(jLabel3.getFont());
        jLabel3.setBackground(Color.CYAN);
        jLabel3.setVisible(true);
        jLabel3.setBounds(x+weight,y-600,weight,height);
        jLabel3.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        jFrame.add(jLabel3,BorderLayout.CENTER);
        String[] conversionPosibilities = new String[]{"2", "8", "10", "16"};
        JComboBox<String> jComboBox = new JComboBox<>(conversionPosibilities);
        String selected = (String) jComboBox.getSelectedItem();
        byte value = Byte.parseByte(selected);
        numericSystemFrom =  value;
        jComboBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        jComboBox.setVisible(true);
        Rectangle jComboBoxRectangle = new Rectangle(x-400,y-550,100,25);
        jComboBox.setBounds(jComboBoxRectangle);
        jComboBox.setBackground(Color.DARK_GRAY);
        jComboBox.addActionListener(e->{
            numericSystemFrom = Byte.parseByte((String) jComboBox.getSelectedItem());
        });
        jFrame.add(jComboBox);
        JComboBox<String> jComboBox2 = new JComboBox<>(conversionPosibilities);
        String selected2 = (String) jComboBox2.getSelectedItem();
        value = Byte.parseByte(selected2);
        numericSystemTo = value;
        System.out.println(selected2);
        jComboBox2.setAlignmentX(Component.CENTER_ALIGNMENT);
        jComboBox2.setVisible(true);
        Rectangle jComboBoxRectangle2 = new Rectangle(x+400,y-550,100,25);
        jComboBox2.setBounds(jComboBoxRectangle2);
        jComboBox2.setBackground(Color.DARK_GRAY);
        jComboBox2.addActionListener(e -> {
            numericSystemTo = Byte.parseByte((String) jComboBox2.getSelectedItem());
        });
        jFrame.add(jComboBox2);
        JTextField jTextField = new JTextField("Random number will display here, convert it to correct numeric system.",2);
        fontMetrics = jTextField.getFontMetrics(jTextField.getFont());
         weight = fontMetrics.stringWidth(jTextField.getText())+50;
         height = fontMetrics.getHeight();
        jTextField.setBounds(x-400,y,weight,height+20);
        jFrame.add(jTextField);
        jTextField.setBackground(Color.GREEN);
        jTextField.setVisible(true);
        JTextField jTextField1 = new JTextField("Insert appropriate value here",2);
        fontMetrics = jTextField1.getFontMetrics(jTextField1.getFont());
         weight = fontMetrics.stringWidth(jTextField1.getText())+50;
         height = fontMetrics.getHeight();
        jTextField1.setBounds(x+400,y,weight,height+20);
        jFrame.add(jTextField1);
        jTextField1.setBackground(Color.GREEN);
        jTextField1.setVisible(true);
        JButton jButton = new JButton("PLAY");
        JButton jButton1 = new JButton("RESTART");
        jButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createAndSOUTRandomNumber();
                String selected = (String) jComboBox.getSelectedItem();
                System.out.println("Using numeric system "+selected);
                convertNumberTo(tmp, selected);
                jTextField.setText(convertedFromAsString);
                System.out.println("Random chosen number in this numeric system is...: "+convertedFromAsString);
                jTextField1.setText("");
            }
        });
        jButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jTextField.setText("");
                jTextField1.setText("");
                jComboBox.setSelectedItem(conversionPosibilities[0]);
                jComboBox2.setSelectedItem(conversionPosibilities[0]);
            }
        });
        jButton.setVisible(true);
        jButton1.setVisible(true);
        fontMetrics = jButton.getFontMetrics(jButton.getFont());
        fontMetrics1 = jButton1.getFontMetrics(jButton1.getFont());
        int paddingX = 40;
        int paddingY = 20;
        int w1 = fontMetrics.stringWidth(jButton.getText()) + paddingX;
        int h1 = fontMetrics.getHeight() + paddingY;
        int w2 = fontMetrics1.stringWidth(jButton1.getText()) + paddingX;
        int h2 = fontMetrics1.getHeight() + paddingY;
        jButton.setBackground(Color.ORANGE);
        jButton1.setBackground(Color.ORANGE);
        jButton.setBounds(x-400,y+400,w1,h1);
        jButton1.setBounds(x+400,y+400,w2,h2);
        jFrame.add(jButton);
        jFrame.add(jButton1);
        JTextArea console = new JTextArea();
        console.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(console);
        scrollPane.setBounds(50, 50, 400, 300);
        jFrame.add(scrollPane);

        JTextArea console2 = new JTextArea();
        console2.setText("Here are the rules of the Game:\n" +
                "If You click Play then a randomly chosen number displays.\n" +
                "Your goal is to get as many points as You can.\n" +
                "You will be getting poinst by giving the right answer." +
                "Your task is to convert number from chosen numeric system to another one." +
                "By giving the right answer You get 2 point, if You answer wrongly the - 1 point.\n"  );
        console2.setCaretColor(Color.BLUE);
        console2.setBorder(BorderFactory.createLineBorder(Color.BLUE,6));
        console2.setEditable(false);
        console2.setBounds(50, 500, 400, 300);
        console2.setVisible(true);
        jFrame.add(console2);
        TextAreaOutputStream taos = new TextAreaOutputStream(console);
        System.setOut(new java.io.PrintStream(taos));
        System.setErr(new java.io.PrintStream(taos));
        jFrame.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("You clicked at frame");
            }
            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println("You hold mouse clicked");
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                System.out.println("You realised mouse button");
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                System.out.println("You pointed the frame");
            }
            @Override
            public void mouseExited(MouseEvent e) {
                System.out.println("You pointed out of the frame");
            }
        });
        jFrame.setVisible(true);
        SwingUtilities.invokeLater(() -> {
            console.append(String.valueOf(text));
        });
    }
    public static void createAndSOUTRandomNumber(){
        Random random = new Random();
        int randomNumber = random.nextInt(1000);
        tmp = randomNumber;
        System.out.println("The number that was drawn: "+randomNumber);
    }
    public static void convertNumberTo(int convertedFrom,String numberSystem){
        String toRetur = "";
        if(numberSystem.equals("2") ){
             toRetur = Integer.toString(convertedFrom, 2);
        } else if (numberSystem.equals("8")) {
             toRetur  = "0"+Integer.toString(convertedFrom, 8);
        }
        else if (numberSystem.equals("10")){
             toRetur = Integer.toString(convertedFrom, 10);
        }else {
             toRetur  = "0x"+Integer.toString(convertedFrom, 16);
        }
        convertedFromAsString = toRetur;
    }
}
 class TextAreaOutputStream extends OutputStream {
    private final JTextArea textArea;
    public TextAreaOutputStream(JTextArea textArea) {
        this.textArea = textArea;
    }
    @Override
    public void write(int b) throws IOException {
        textArea.append(String.valueOf((char) b));
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }
}