
package GUI;
import EntityList.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Files.*;

public class HomePage extends JFrame implements ActionListener{
	JPanel panel;
	JButton btnEmployeeManager, btnMedicineManager, btnCustomerManager, logout;
	JLabel label;
	EmployeeList employeeList;
	MedicineList medicineList;
	CustomerList customerList;
	Login login;
	Font font = new Font("Bookman Old Style", Font.BOLD, 20);
	Font font2 = new Font("Bookman Old Style", Font.BOLD, 30);
	
	public HomePage(Login login, EmployeeList employeeList, MedicineList medicineList, CustomerList customerList){ 
		super("Homepage");
		this.login = login;
		this.employeeList = employeeList;
		this.medicineList = medicineList;
		this.customerList = customerList;
        this.setSize(700, 450);
        this.setLocation(400, 200);
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		 panel = new JPanel();
		 panel.setBounds (0,0,700,450);
		 panel.setOpaque(false);
		 panel.setLayout(null);
		 this.add(panel);

		
		//Label
		label = new JLabel("Welcome to Homepage");
		label.setBounds(180,20,400,40);
		label.setFont(font2);
		this.add(label);

		//Buttons
		btnEmployeeManager = new JButton("Employee Manager");
        btnEmployeeManager.setBounds(230, 80, 240, 60);
        btnEmployeeManager.setFont(font);
		btnEmployeeManager.setForeground(Color.WHITE);
		btnEmployeeManager.setBackground(new Color(76, 141, 245));
        btnEmployeeManager.addActionListener(this);
        this.add(btnEmployeeManager);
		
		btnMedicineManager = new JButton("Medicine Manager");
        btnMedicineManager.setBounds(230, 160, 240, 60);
        btnMedicineManager.setFont(font);
		btnMedicineManager.setForeground(Color.WHITE);
		btnMedicineManager.setBackground(new Color(76, 141, 245));
        btnMedicineManager.addActionListener(this);
        this.add(btnMedicineManager);
		
		btnCustomerManager = new JButton("Customer Manager");
        btnCustomerManager.setBounds(230, 240, 240, 60);
        btnCustomerManager.setFont(font);
		btnCustomerManager.setForeground(Color.WHITE);
		btnCustomerManager.setBackground(new Color(76, 141, 245));
        btnCustomerManager.addActionListener(this);
        this.add(btnCustomerManager);

		logout = new JButton("logout");
        logout.setBounds(530, 340, 100, 40);
        logout.setFont(font);
		logout.setForeground(Color.WHITE);
		logout.setBackground(new Color(214, 36, 36));
        logout.addActionListener(this);
        this.add(logout);
		
		
		
			panel.add(label);
		panel.add(btnEmployeeManager);
        panel.add(btnMedicineManager);
        panel.add(btnCustomerManager);
		panel.add(logout);
	

		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
		
        if(btnEmployeeManager == e.getSource()){
			
		
			 EmployeeList employeeList = new EmployeeList(100);
			    EmployeeFileIO.loadAllEmployees(employeeList);
	        	EmployeePage ep =	new EmployeePage(this, employeeList);
			
			  
			this.setVisible(false);
		}
		else if(btnMedicineManager == e.getSource()){
			//new MedicinePage(this, medicineList);
			
			 MedicineList medicineList = new MedicineList(100);
                 MedicineFileIO.loadAllMedicines(medicineList);
				 MedicinePage mp = new MedicinePage (this , medicineList);
			this.setVisible(false);
		}
		else if(btnCustomerManager == e.getSource()){
			//new CustomerPage(this, customerList);
			
			 CustomerList customerList = new CustomerList(100);
              CustomerFileIO.loadAllCustomers(customerList);
			CustomerPage cp = new CustomerPage (this , customerList);
			
			this.setVisible(false);
		}
		else if(logout == e.getSource()){
			int option = JOptionPane.showConfirmDialog(this,"Do you want to logout?");
			if(option == JOptionPane.YES_OPTION){
				this.dispose();
				login.setVisible(true);
			}
		}
    }

}