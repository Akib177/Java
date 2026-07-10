
package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import Entity.*;
import EntityList.*;
import Files.*;


public class CustomerPage extends JFrame implements ActionListener{
	Font font25 = new Font("Cambria",Font.PLAIN,25);
	Font font20 = new Font("Cambria",Font.PLAIN,20);
	Font font15 = new Font("Cambria",Font.PLAIN,15);
	
	
	
	JTextField personName,mobileNumber,age,address;
	JTextArea textArea;
	
	
	JButton deleteBtn,addBtn,backBtn;
	
	
	CustomerList customers;
	HomePage homepage;
	public CustomerPage(HomePage homepage, CustomerList customers){
		super("Customer Page");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(700,600);
		this.setLocation(250,50);
		this.setLayout(null);
		
		this.homepage = homepage;
		this.customers = customers;
		
		//Welcome Title
		JLabel title = new JLabel("Welcome to Customer Management Page");
		title.setBounds(100,10,500,40); //x,y,w,h
		title.setFont(font25);
		this.add(title);
		
		int vPos = 60;
		int gap=40;
		
		//Name Lable
		JLabel nameLabel = new JLabel(" Name");
		nameLabel.setBounds(10,vPos,150,30); //x,y,w,h
		nameLabel.setFont(font20);
		this.add(nameLabel);
		
		//Name TextField
		personName = new JTextField();
		personName.setBounds(150,vPos,150,30); //x,y,w,h
		personName.setFont(font20);
		this.add(personName);
		
		vPos+=gap;
		
		
		//-------mobile number-------//
		//label
		JLabel mobileNumberLabel = new JLabel("Phn Number");
		mobileNumberLabel.setBounds(10,vPos,150,30); //x,y,w,h
		mobileNumberLabel.setFont(font20);
		this.add(mobileNumberLabel);
		
		
		//phn number TextField
		mobileNumber = new JTextField();
		mobileNumber.setBounds(150,vPos,150,30); //x,y,w,h
		mobileNumber.setFont(font20);
		this.add(mobileNumber);
		
		vPos+=gap;
		
		
		//--------age---------
		//label
		JLabel ageLabel = new JLabel("age");
		ageLabel.setBounds(10,vPos,150,30); //x,y,w,h
		ageLabel.setFont(font20);
		this.add(ageLabel);
		
		//age TextField
		age = new JTextField();
		age.setBounds(150,vPos,150,30); //x,y,w,h
		age.setFont(font20);
		this.add(age);
		
		vPos+=gap;
		
		
		//--------address--------
		//label
		JLabel addressLabel = new JLabel("address");
		addressLabel.setBounds(10,vPos,150,30); //x,y,w,h
		addressLabel.setFont(font20);
		this.add(addressLabel);
		
		//age TextField
		address = new JTextField();
		address.setBounds(150,vPos,150,30); //x,y,w,h
		address.setFont(font20);
		this.add(address);
		
		vPos+=gap;
		
		
		
		
		//Text Area for data Display
		textArea = new JTextArea();
		textArea.setFont(font15);
		
		JScrollPane jsp = new JScrollPane(textArea);
		jsp.setBounds(350,60,300,450);
		this.add(jsp);
		
		updateTextArea();
		
		//Button
		addBtn = new JButton("Add Button");
		addBtn.setBounds(150,400,150,30); //x,y,w,h
		addBtn.setFont(font20);
		addBtn.setBackground(new Color(87,70,229));
		addBtn.setForeground(Color.WHITE);
		addBtn.addActionListener(this);
		this.add(addBtn);
		
		
		//Button
		deleteBtn = new JButton("Delete");
		deleteBtn.setBounds(150,440,150,30); //x,y,w,h
		deleteBtn.setFont(font20);
		deleteBtn.setBackground(Color.RED);
		deleteBtn.setForeground(Color.WHITE);
		deleteBtn.addActionListener(this);
		this.add(deleteBtn);
		
		//Button
		backBtn = new JButton("<=Back");
		backBtn.setBounds(150,480,150,30); //x,y,w,h
		backBtn.setFont(font20);
		backBtn.setBackground(Color.RED);
		backBtn.setForeground(Color.WHITE);
		backBtn.addActionListener(this);
		this.add(backBtn);
		
		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == deleteBtn){
			Customer c = customers.getByPersonName(personName.getText());
			if(c!=null){
				customers.remove(personName.getText());
				JOptionPane.showMessageDialog(this,"customer Deleted");
			}
			else{
				JOptionPane.showMessageDialog(this,"customer Not Found","Warning",JOptionPane.ERROR_MESSAGE);
			}
			updateTextArea();
		}
		else if(e.getSource() == addBtn){
			System.out.println("Add Clicked");			
			Customer c = new Customer(personName.getText(),mobileNumber.getText(),address.getText(),
								Integer.parseInt(age.getText()) );
			customers.insert(c);
			CustomerFileIO.addCustomer(c);
			updateTextArea();
		}
		else if(e.getSource() == backBtn){
			homepage.setVisible(true);
			this.dispose();
		}
		
	}
	public void updateTextArea(){
		textArea.setText(customers.getAllCustomerAsString());
	}
}	