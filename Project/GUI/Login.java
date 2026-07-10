
package GUI;
import Files.*;
import EntityList.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {
    JLabel userNameLabel, userPassLabel, loginLabel;
    JTextField userName;
    JPasswordField password;
    JButton btnLogin;

    Font font = new Font("Bookman Old Style", Font.BOLD, 20);
    Font font2 = new Font("Bookman Old Style", Font.BOLD, 40);

    public Login() {
        super("Login");
        this.setSize(700, 450);
        this.setLocation(400, 200);
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		btnLogin = new JButton("Login");
        btnLogin.setBounds(425, 260, 180, 40);
        btnLogin.setFont(font);
        btnLogin.setForeground(Color.WHITE);
		btnLogin.setBackground(new Color(76, 141, 245));
        btnLogin.addActionListener(this);
        this.add(btnLogin);

     
        

        //Welcome Label
        loginLabel = new JLabel("Login");
        loginLabel.setBounds(470, 30, 180, 50);
        loginLabel.setFont(font2);
        this.add(loginLabel);

        // USER NAME Label
        userNameLabel = new JLabel("User Name");
        userNameLabel.setBounds(390, 80, 180, 40);
        userNameLabel.setFont(font);
        this.add(userNameLabel);

        // USER NAME TextField
        userName = new JTextField();
        userName.setBounds(390, 120, 240, 40);
        userName.setFont(font);
        this.add(userName);

        // User Password Label
        userPassLabel = new JLabel("Password");
        userPassLabel.setBounds(390, 170, 150, 40);
        userPassLabel.setFont(font);
        this.add(userPassLabel);

        // User Password Password Field
        password = new JPasswordField();
        password.setBounds(390, 210, 240, 40);
        password.setEchoChar('*');
        password.setFont(font);
        this.add(password);

        this.setVisible(true);

		
		
    }


    public void actionPerformed(ActionEvent e) {
        if (btnLogin == e.getSource()) {
            String name = userName.getText();
            String pass = String.valueOf(password.getPassword());
    
        try {
            if (name.equals("akib") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                
              EmployeeList employeeList = new EmployeeList(100);
                //   EmployeeFileIO.loadAllEmployees(employeeList);
				// new EmployeePage(this,employeeList);


                MedicineList medicineList = new MedicineList(100);
               //  MedicineFileIO.loadAllMedicines(medicineList);
				// new MedicinePage(this,medicineList);


              CustomerList customerList = new CustomerList(100);
             //CustomerFileIO.loadAllCustomers(customerList);
		    	//new CustomerPage(this,customerList);

               new HomePage(this, employeeList, medicineList, customerList);
    
                userName.setText("");
                password.setText("");
                this.setVisible(false);
            }
			else {
				   JOptionPane.showMessageDialog(this, "Invalid User Name or Password", 
											  "Error",JOptionPane.ERROR_MESSAGE);
			}
        }
        
    
        catch (Exception exp) {
            
            JOptionPane.showMessageDialog(this, "Invalid User Name or Password", 
											  "Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
    

