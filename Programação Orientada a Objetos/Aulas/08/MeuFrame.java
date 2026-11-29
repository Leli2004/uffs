
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MeuFrame extends JFrame implements ActionListener {
    JButton button;
    JFrame frame;
    JLabel label1;
    JLabel label2;
    JPanel panel;
    JTextField textField;
    JOptionPane optionPane;

    public MeuFrame() {

        button = new JButton();
        button.setText("eu sou um bobão");
        button.setBounds(100, 25, 70, 100);
        button.setFont(new java.awt.Font("MV boli", java.awt.Font.PLAIN, 20));
        button.setBackground(Color.lightGray);

        label1 = new JLabel();
        label1.setVerticalAlignment(JLabel.TOP);
        label1.setHorizontalAlignment(JLabel.CENTER);
        label1.setText("Label 1 aqui");
        label1.setBounds(150, 50, 250, 250);
        label1.setOpaque(true);
        label1.setBackground(new java.awt.Color(0, 0, 0));
        label1.setForeground(new java.awt.Color(255, 255, 255));
        label1.setFont(new java.awt.Font("MV boli", java.awt.Font.PLAIN, 20));

        label2 = new JLabel();
        label2.setVerticalAlignment(JLabel.TOP);
        label2.setHorizontalAlignment(JLabel.CENTER);
        label2.setText("Label 2 aqui");
        label2.setBounds(150, 50, 250, 250);
        label2.setOpaque(true);
        label2.setBackground(new java.awt.Color(0, 0, 0));
        label2.setForeground(new java.awt.Color(255, 255, 255));
        label2.setFont(new java.awt.Font("MV boli", java.awt.Font.PLAIN, 20));

        textField = new JTextField();
        textField.setBounds(200, 50, 100, 100);
        textField.setPreferredSize(new Dimension(150, 30));

        panel = new JPanel();
        panel.setBounds(50, 50, 150, 150);
        panel.setBackground(new java.awt.Color(100, 0, 0));

        optionPane = new JOptionPane();
        
        frame = new JFrame();
        frame.setTitle("JFrame da leli :)");
        frame.setSize(500, 500);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel.add(button);
        panel.add(label1);
        panel.add(label2);
        panel.add(textField);
        frame.add(panel);
    }   

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            System.out.println("Clicou");

            optionPane.showMessageDialog(null, "Você digitou " + textField.getText() 
                + " Mensagem" + JOptionPane.INFORMATION_MESSAGE);
        }
    }

}
