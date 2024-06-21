import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class StartFrame {
    public static JFrame frame;
    public static JPanel panel, top_panel;
    public static JLabel ulabel, plabel, topLabel;
    private static JButton buttonSI, buttonSU, buttonE;
    private static JTextField utextfield;
    private static JPasswordField passfield;

    public static void main(String[] args) {
        frame = new JFrame("Mim And Arnob");
        panel = new JPanel();
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null);

        topLabel = new JLabel();
        top_panel = new JPanel();
        topLabel.setBackground(new Color(65, 105, 225));
        topLabel.setForeground(new Color(192, 192, 192));
        topLabel.setFont(new Font("cambria", Font.PLAIN, 30));
        topLabel.setText("Welcome to Pubali Bank Limited");
        topLabel.setHorizontalAlignment(JLabel.CENTER);
        topLabel.setOpaque(true);

        top_panel.setLayout(new BorderLayout());
        top_panel.setBounds(0, 0, 400, 150);
        top_panel.add(topLabel);
        frame.add(top_panel, BorderLayout.NORTH);

        panel.setLayout(null);

        ulabel = new JLabel("Username:");
        ulabel.setBounds(120, 50, 80, 25); // Centered within the panel
        panel.add(ulabel);

        utextfield = new JTextField();
        utextfield.setBounds(210, 50, 150, 25); // Centered within the panel
        panel.add(utextfield);

        plabel = new JLabel("Password:");
        plabel.setBounds(120, 90, 80, 25); // Centered within the panel
        panel.add(plabel);

        passfield = new JPasswordField();
        passfield.setBounds(210, 90, 150, 25); // Centered within the panel
        panel.add(passfield);

        buttonSI = new JButton("Sign In");
        buttonSI.setBounds(110, 130, 80, 25); // Centered within the panel
        buttonSI.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });
        panel.add(buttonSI);

        buttonSU = new JButton("Sign Up");
        buttonSU.setBounds(210, 130, 80, 25); // Centered within the panel
        buttonSU.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });
        panel.add(buttonSU);

        buttonE = new JButton("Exit");
        buttonE.setBounds(310, 130, 80, 25); // Centered within the panel
        buttonE.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });
        panel.add(buttonE);

        frame.add(panel);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}




