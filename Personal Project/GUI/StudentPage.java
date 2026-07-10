package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import Entity.*;
import EntityList.*;
import File.*;

public class StudentPage extends JFrame implements ActionListener{
	Font font25 = new Font("Cambria",Font.PLAIN,25);
	Font font20 = new Font("Cambria",Font.PLAIN,20);
	Font font15 = new Font("Cambria",Font.PLAIN,15);
	
	
	JTextField name,id,age,cgpa;
	JTextArea textArea;
	
	JButton deleteBtn,addBtn,backBtn;
	
	StudentList students;
	Login login;
	public StudentPage(Login login, StudentList students){
		super("Student Page");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(700,600);
		this.setLocation(250,50);
		this.setLayout(null);
		
		this.login = login;
		this.students = students;
		
		//Welcome Title
		JLabel title = new JLabel("Welcome to Student Management Page");
		title.setBounds(100,10,500,40); //x,y,w,h
		title.setFont(font25);
		this.add(title);
		
		int vPos = 60;
		int gap=40;
		//Name Lable
		JLabel nameLabel = new JLabel("Full Name");
		nameLabel.setBounds(10,vPos,150,30); //x,y,w,h
		nameLabel.setFont(font20);
		this.add(nameLabel);
		
		//Name TextField
		name = new JTextField();
		name.setBounds(150,vPos,150,30); //x,y,w,h
		name.setFont(font20);
		this.add(name);
		
		vPos+=gap;
		//---------------ID-------------
		JLabel idLabel = new JLabel("Student ID");
		idLabel.setBounds(10,vPos,150,30); //x,y,w,h
		idLabel.setFont(font20);
		this.add(idLabel);

		id = new JTextField();
		id.setBounds(150,vPos,150,30); //x,y,w,h
		id.setFont(font20);
		this.add(id);
		
		vPos+=gap;
		//---------------Age-------------
		JLabel ageLabel = new JLabel("Age");
		ageLabel.setBounds(10,vPos,150,30); //x,y,w,h
		ageLabel.setFont(font20);
		this.add(ageLabel);

		age = new JTextField();
		age.setBounds(150,vPos,150,30); //x,y,w,h
		age.setFont(font20);
		this.add(age);
		
		vPos+=gap;
		//---------------Cgpa-------------
		JLabel cgpaLabel = new JLabel("CGPA");
		cgpaLabel.setBounds(10,vPos,150,30); //x,y,w,h
		cgpaLabel.setFont(font20);
		this.add(cgpaLabel);

		cgpa = new JTextField();
		cgpa.setBounds(150,vPos,150,30); //x,y,w,h
		cgpa.setFont(font20);
		this.add(cgpa);
		
		vPos+=gap;
		JComboBox comboBox = new JComboBox(new String[]{"Male","Female"});
		comboBox.setBounds(150,vPos,150,30); //x,y,w,h
		comboBox.setFont(font20);
		this.add(comboBox);
		
		
		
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
			Student s = students.getById(id.getText());
			if(s!=null){
				students.remove(id.getText());
				JOptionPane.showMessageDialog(this,"Student Deleted");
			}
			else{
				JOptionPane.showMessageDialog(this,"Student Not Found","Warning",JOptionPane.ERROR_MESSAGE);
			}
			updateTextArea();
		}
		else if(e.getSource() == addBtn){
			System.out.println("Add Clicked");			
			Student s = new Student(name.getText(),id.getText(),
								Integer.parseInt(age.getText()), 
								Float.parseFloat(cgpa.getText()));
			students.insert(s);
			FileIO.addStudent(s);
			updateTextArea();
		}
		else if(e.getSource() == backBtn){
			login.setVisible(true);
			this.dispose();
		}
		
	}
	
	public void updateTextArea(){
		textArea.setText(students.getAllStudentAsString());
	}
}