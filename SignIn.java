import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
public class SignIn {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Bank Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame .setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        JPanel depositPanel = new JPanel();
        depositPanel.add(new JLabel("Deposit"));
        JLabel userLabel = new JLabel("User:");
        JTextField userField = new JTextField();
        depositPanel.add(userLabel);
        depositPanel.add(userField);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        depositPanel.add(nameLabel);
        depositPanel.add(nameField);

        JLabel accountNoLabel = new JLabel("Account No:");
        JTextField accountNoField = new JTextField();
        depositPanel.add(accountNoLabel);
        depositPanel.add(accountNoField);

        JLabel accountBalanceLabel = new JLabel("Account Balance:");
        JTextField accountBalanceField = new JTextField();
        depositPanel.add(accountBalanceLabel);
        depositPanel.add(accountBalanceField);

        JLabel depositAmountLabel = new JLabel("Deposit Amount:");
        JTextField depositAmountField = new JTextField();
        depositPanel.add(depositAmountLabel);
        depositPanel.add(depositAmountField);

        JButton depositButton = new JButton("Deposit");
        depositButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Perform deposit action here
                // Example: Retrieve values from fields and perform deposit
                String user = userField.getText();
                String name = nameField.getText();
                String accountNo = accountNoField.getText();
                String accountBalance = accountBalanceField.getText();
                String depositAmount = depositAmountField.getText();

                // Perform the deposit operation or any other logic
                // For example, display a message for demonstration
                JOptionPane.showMessageDialog(frame, "Deposit of $" + depositAmount + " successful for account number " + accountNo);
            }
        });
        depositPanel.add(depositButton);

        JPanel withdrawPanel = new JPanel();
        withdrawPanel.add(new JLabel("Withdraw"));

        JPanel transferPanel = new JPanel();
        transferPanel.add(new JLabel("Transfer"));

        JPanel profilePanel = new JPanel();
        profilePanel.add(new JLabel("Profile"));

        JPanel accountListPanel = new JPanel();
        accountListPanel.add(new JLabel("Account List"));



        private DefaultTableModel parseFlightData() {
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Acc");
            model.addColumn("Acc_Type");
            model.addColumn("Name");
            model.addColumn("Gender");
            model.addColumn("Mobile");
            model.addColumn("Address");
            
            String filePath ="classes/Bank.txt";
               
                   try {
                    FileReader reader = new FileReader(filePath);
                    BufferedReader br = new BufferedReader(reader);
                    String line;// To store flight information
                    String[] flightInfo = new String[8];
                    while ((line = br.readLine()) != null) {
                        if (line.equals("-----------------------------")) {
                            model.addRow(flightInfo); // Add the data to the table
                            flightInfo = new String[7]; // Reset the flightInfo array
                        } else {
                            String[] parts = line.split(": ");
                            if (parts.length == 2) {
                                String columnName = parts[0];
                                String columnValue = parts[1];
                                switch (columnName) {
                                    case "":
                                        flightInfo[0] = columnValue;
                                        break;
                                    case "Acc":
                                        flightInfo[1] = columnValue;
                                        break;
                                    case "MICR.No":
                                        flightInfo[2] = columnValue;
                                        break;
                                    case "Acc_Type":
                                        flightInfo[3] = columnValue;
                                        break;
                                    case "Name":
                                        flightInfo[4] = columnValue;
                                        break;
                                    case "Gender":
                                        flightInfo[5] = columnValue;
                                        break;
                                    case "Mobile":
                                        flightInfo[6] = columnValue;
                                        case "Address":
                                        flightInfo[7]=columnValue;
                                        break;
                                }
                            }
                        }
                    }
                    br.close();
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
        
                return model;
        }










        JPanel transactionPanel = new JPanel();
        transactionPanel.add(new JLabel("Transaction"));

        JPanel viewBalancePanel = new JPanel();
        viewBalancePanel.add(new JLabel("View Balance"));

        JPanel changePinPanel = new JPanel();
        changePinPanel.add(new JLabel("Change Pin"));

        tabbedPane.addTab("Acc", depositPanel);
        tabbedPane.addTab("", withdrawPanel);
        tabbedPane.addTab("Transfer", transferPanel);
        tabbedPane.addTab("Profile", profilePanel);
        tabbedPane.addTab("Account List", accountListPanel);
        tabbedPane.addTab("Transaction", transactionPanel);
        tabbedPane.addTab("View Balance", viewBalancePanel);
        tabbedPane.addTab("Change Pin", changePinPanel);

        frame.add(tabbedPane);
        frame.setVisible(true);
    }
}