package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import Entity.*;
import EntityList.*;
import File.*;

public class Register extends JFrame implements ActionListener{
	
    JLabel userNameLable, userPassLabel;
    JTextField userName;
    JPasswordField password;
    JButton btnLogin;
	
    Font font = new Font("cambria", Font.PLAIN, 20);

    public Register() {
        super("Register Page");
        this.setSize(400, 300);
        this.setLocation(300, 200);
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);


		//USER NAME Lable
        userNameLable = new JLabel("User Name");
        userNameLable.setBounds(30, 50, 100, 25);
        userNameLable.setFont(font);
        this.add(userNameLable);
		//USER NAME TextField
        userName = new JTextField();
        userName.setBounds(150, 50, 150, 25);
        userName.setFont(font);
        this.add(userName);
		
		//User Password Label 
        userPassLabel = new JLabel("Password");
        userPassLabel.setBounds(30, 100, 100, 25);
        userPassLabel.setFont(font);
        this.add(userPassLabel);
		//User Password Password Field
        password = new JPasswordField();
        password.setBounds(150, 100, 150, 25);
		password.setEchoChar('*');
        password.setFont(font);
        this.add(password);

        btnLogin = new JButton("Register");
        btnLogin.setBounds(165, 140, 120, 35);
        btnLogin.setFont(font);
        btnLogin.addActionListener(this);
        this.add(btnLogin);

        this.setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {
        if (btnLogin == e.getSource()) {
            String name = userName.getText();
            String pass = String.valueOf(password.getPassword());
			FileIO.addUser(name,pass);
			JOptionPane.showMessageDialog(this,"User Registered!");
			this.dispose();
        }
    }
}
