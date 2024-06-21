import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
 class signUpFrame{
     
    String  name ,DOB,nationality,gender,address,account,accoounttype,caste,mobile;





     public static JFrame frame;
     public static JLabel nameLabel,
     DOBLabel,
     nationalityLabel,
     genderLabel,
     addressLabel,
     accountLabel,
     accountTypeLabel,
     casteLabel,
     mobileLabel;
     public static JTextField nameTextField,
     DOBTextField,
     nationalityTextField,
     genderTextField,
     addressTextField,
     accountTextField,
     accountTypeTextField,
     casteTextField,
     mobileTextField;


     public void createFile() {
      FileWriter writer;
       String filePath ="FlyUSA/controller/Admin/flights.txt";
      try {
          writer = new FileWriter(filePath, true); // Append mode
          writer.write("Flight No: " + flightNo + "\n");
          writer.write("Pilot Name: " + pilotName + "\n");
          writer.write("Arrival Time: " + arrivalTime + "\n");
          writer.write("Departure Time: " + departureTime + "\n");
          writer.write("Flying From: " + from + "\n");
          writer.write("Flying To: " + to + "\n");
          writer.write("Class: " + flightClass + "\n");
          writer.write("-----------------------------\n");
          writer.close();
          JOptionPane.showMessageDialog(null, "Flight information saved to file successfully!");
      } catch (IOException io) {
          System.out.println("An error occurred while saving flight information to file.");
          io.printStackTrace();//To know the erronous line
      }
  }

     public static void main(String[] args) {
        
        frame = new JFrame("Bank Management");
        frame.setSize(800,600);

        frame.setLocationRelativeTo(null);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(10, 60, 80, 25);
        nameTextField = new JTextField(12);
        nameTextField.setBounds(100, 60, 165, 25);
        
        DOBLabel = new JLabel("Date of Birth");
        DOBLabel.setBounds(10, 60, 80, 25);
        DOBTextField = new JTextField(12)
        DOBTextField.setBounds(100, 60, 165, 25);
        
        nationalityLabel = new JLabel("Nationality");
        nationalityLabel.setBounds(10, 60, 80, 25);
        nationalityTextField = new JTextField();
        nationalityTextField.setBounds(100, 60, 165, 25);
        
        genderLabel = new JLabel("Gender");
        genderLabel.setBounds(10, 60, 80, 25);
        genderTextField = new JTextField(12);
        genderTextField.setBounds(100, 60, 165, 25);
        
        addressLabel = new JLabel("Address");
        addressLabel.setBounds(10, 60, 80, 25);
        addressTextField = new JTextField(12);
        addressTextField.setBounds(100, 60, 165, 25);
        
        accountLabel = new JLabel("Account No:");
        accountLabel.setBounds(10, 60, 80, 25);
        accountTextField= new JTextField(12);
        accountTextField.setBounds(100, 60, 165, 25);
        
        accountTypeLabel = new JLabel("Account Type");
        accountTypeLabel.setBounds(10, 60, 80, 25);
        accountTypeTextField = new JTextField(12);
        accountTypeTextField.setBounds(100, 60, 165, 25);
      
        casteLabel = new JLabel("Caste");
        casteLabel.setBounds(10, 60, 80, 25);
        casteTextField = new JTextField(12);
        casteTextField.setBounds(100, 60, 165, 25);
      
        mobileLabel = new JLabel("Mobile NO");
        mobileLabel.setBounds(10, 60, 80, 25);
        mobileTextField = new JTextField(12);
        mobileTextField.setBounds(100, 60, 165, 25);
        

        JButton createButton = new JButton("create");
        createButton.setBounds(10, 230, 80, 25);
    createButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                name=nameTextField.getText();
                DOB =DOBTextField.getText();
               nationality = nationalityTextField.getText();
                gender =genderTextField.getText();
                account=accountTextField.getText();
                address = addressTextField.getText();
                  accountype =accountTypeTextField.getText();
                caste = casteTextField.getText();
                mobile=mobileTextField.getText();
                createFile();
                frame.dispose(); // Close the window after saving

            }
        });
      


     }



    
}