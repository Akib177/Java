
package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import Entity.*;
import EntityList.*;

public class EmployeePage extends JFrame implements ActionListener{
	Font font25 = new Font("Cambria",Font.PLAIN,25);
	Font font20 = new Font("Cambria",Font.PLAIN,20);
	Font font15 = new Font("Cambria",Font.PLAIN,15);
	
	
	JTextField personName,employeeId,age,mobileNumber,address,gender;
	JTextArea textArea;
	
	JButton deleteBtn,addBtn,backBtn;
	
	EmployeeList employees;
	HomePage homePage;
	public EmployeePage(HomePage homePage, EmployeeList employees){
		super("Employee Page");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(700,600);
		this.setLocation(250,50);
		this.setLayout(null);
		
		this.homePage = homePage;
		this.employees = employees;
		
		//Welcome Title
		JLabel title = new JLabel("Employee of this pharmacy");
		title.setBounds(100,10,500,40); 
		title.setFont(font25);
		this.add(title);
		
		int vPos = 60;
		int gap=40;
		
		//Name Lable
		JLabel personNameLabel = new JLabel("Full Name");
		personNameLabel.setBounds(10,vPos,150,30);
		personNameLabel.setFont(font20);
		this.add(personNameLabel);
		
		//Name TextField
		personName = new JTextField();
		personName.setBounds(150,vPos,150,30); 
		personName.setFont(font20);
		this.add(personName);
		
		vPos+=gap;
		
		//  ID
		JLabel employeeIdLabel = new JLabel("Employee ID");
		employeeIdLabel.setBounds(10,vPos,150,30);
		employeeIdLabel.setFont(font20);
		this.add(employeeIdLabel);

		employeeId = new JTextField();
		employeeId.setBounds(150,vPos,150,30); 
		employeeId.setFont(font20);
		this.add(employeeId);
		
		vPos+=gap;
		
		//---------------Age-------------
		JLabel ageLabel = new JLabel("Age");
		ageLabel.setBounds(10,vPos,150,30); 
		ageLabel.setFont(font20);
		this.add(ageLabel);

		age = new JTextField();
		age.setBounds(150,vPos,150,30); 
		age.setFont(font20);
		this.add(age);
		
		vPos+=gap;
		
		// Mobile number
		JLabel mobileNumberLabel = new JLabel("Mobile Number");
		mobileNumberLabel.setBounds(10,vPos,150,30); 
		mobileNumberLabel.setFont(font20);
		this.add(mobileNumberLabel);

		mobileNumber = new JTextField();
		mobileNumber.setBounds(150,vPos,150,30); 
		mobileNumber.setFont(font20);
		this.add(mobileNumber);
		
		vPos+=gap;
		
		// Address
		JLabel addressLabel = new JLabel("Address");
		addressLabel.setBounds(10,vPos,150,30); 
		addressLabel.setFont(font20);
		this.add(addressLabel);

		address = new JTextField();
		address.setBounds(150,vPos,150,30); 
		address.setFont(font20);
		this.add(address);
		
		vPos+=gap;
		//  Gender
		JLabel genderLabel = new JLabel("gender");
		genderLabel.setBounds(10,vPos,150,30); 
		genderLabel.setFont(font20);
		this.add(genderLabel);

		gender = new JTextField();
		gender.setBounds(150,vPos,150,30); 
		gender.setFont(font20);
		this.add(gender);
		
		vPos+=gap;
	
		
		
		//Text Area for data Display
		textArea = new JTextArea();
		textArea.setFont(font15);
		
		JScrollPane jsp = new JScrollPane(textArea);
		jsp.setBounds(350,60,300,450);
		this.add(jsp);
		
		//Add Button
		addBtn = new JButton("Add Employee");
		addBtn.setBounds(150,400,150,30); 
		addBtn.setFont(font20);
		addBtn.setBackground(new Color(87,70,229));
		addBtn.setForeground(Color.WHITE);
		addBtn.addActionListener(this);
		this.add(addBtn);
		
		
		//Delete Button
		deleteBtn = new JButton("Delete ");
		deleteBtn.setBounds(150,440,150,30);  
		deleteBtn.setFont(font20);
		deleteBtn.setBackground(Color.RED);
		deleteBtn.setForeground(Color.WHITE);
		deleteBtn.addActionListener(this);
		this.add(deleteBtn);
		
		//Back Button
		backBtn = new JButton("<=Back");
		backBtn.setBounds(150,480,150,30);  
		backBtn.setFont(font20);
		backBtn.setBackground(Color.RED);
		backBtn.setForeground(Color.WHITE);
		backBtn.addActionListener(this);
		this.add(backBtn);
		
		
		
		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == deleteBtn){
			Employee s = employees.getByName(personName.getText());
			if(s!=null){
				employees.Remove(personName.getText());
				JOptionPane.showMessageDialog(this,"Employee Deleted");
			}
			else{
				JOptionPane.showMessageDialog(this,"Employee Not Found","Warning",JOptionPane.ERROR_MESSAGE);
			}
			updateTextArea();
		}
		else if(e.getSource() == addBtn){
			System.out.println("Add Clicked");			
			Employee s = new Employee(personName.getText(),employeeId.getText(),
						    	    mobileNumber.getText(),
			                     address.getText(), gender.getText(),Integer.parseInt(age.getText()));
			
			
			updateTextArea();  
			employees.Insert(s);
		}
		else if(e.getSource() == backBtn){
			homePage.setVisible(true);
			this.dispose();
		}
		
	}
	
	public void updateTextArea(){
		textArea.setText(employees.getAllEmployeeAsString());
	}
}