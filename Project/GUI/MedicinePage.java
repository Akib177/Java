package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import Entity.*;
import EntityList.*;
import Files.*;


public class MedicinePage extends JFrame implements ActionListener{
    Font font25 = new Font("Cambria",Font.PLAIN,25);
    Font font20 = new Font("Cambria",Font.PLAIN,20);
    Font font15 = new Font("Cambria",Font.PLAIN,15);
    
    
    
    JTextField medicineName, medicineCode, sellAmount, expDate, scientificName;
    JTextArea textArea;
    
    
    JButton deleteBtn, addBtn, backBtn;
    
    
    MedicineList medicines;
    HomePage homepage;
    public MedicinePage(HomePage homepage, MedicineList medicines){
        super("Medicine Page");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700,600);
        this.setLocation(250,50);
        this.setLayout(null);
        
        this.homepage = homepage;
        this.medicines = medicines;
        
        //Welcome Title
        JLabel title = new JLabel("Welcome to Medicine Management Page");
        title.setBounds(100,10,500,40); //x,y,w,h
        title.setFont(font25);
        this.add(title);
        
        int vPos = 60;
        int gap=40;
        
        //Medicine Name Label
        JLabel nameLabel = new JLabel("Medicine Name");
        nameLabel.setBounds(10,vPos,150,30); //x,y,w,h
        nameLabel.setFont(font20);
        this.add(nameLabel);
        
        //Medicine Name TextField
        medicineName = new JTextField();
        medicineName.setBounds(150,vPos,150,30); //x,y,w,h
        medicineName.setFont(font20);
        this.add(medicineName);
        
        vPos+=gap;
        
        
        //Medicine Code
        JLabel codeLabel = new JLabel("Medicine Code");
        codeLabel.setBounds(10,vPos,150,30); //x,y,w,h
        codeLabel.setFont(font20);
        this.add(codeLabel);
        
        //Medicine Code TextField
        medicineCode = new JTextField();
        medicineCode.setBounds(150,vPos,150,30); //x,y,w,h
        medicineCode.setFont(font20);
        this.add(medicineCode);
        
        vPos+=gap;
        
        
        //Sell Amount
        JLabel sellAmountLabel = new JLabel("Sell Amount");
        sellAmountLabel.setBounds(10,vPos,150,30); //x,y,w,h
        sellAmountLabel.setFont(font20);
        this.add(sellAmountLabel);
        
        //Sell Amount TextField
        sellAmount = new JTextField();
        sellAmount.setBounds(150,vPos,150,30); //x,y,w,h
        sellAmount.setFont(font20);
        this.add(sellAmount);
        
        vPos+=gap;
        
        
        //Expiration Date
        JLabel expDateLabel = new JLabel("Expiration Date");
        expDateLabel.setBounds(10,vPos,150,30); //x,y,w,h
        expDateLabel.setFont(font20);
        this.add(expDateLabel);
        
        //Expiration Date TextField
        expDate = new JTextField();
        expDate.setBounds(150,vPos,150,30); //x,y,w,h
        expDate.setFont(font20);
        this.add(expDate);
        
        vPos+=gap;
        
        //Scientific Name
        JLabel scientificNameLabel = new JLabel("Scientific Name");
        scientificNameLabel.setBounds(10,vPos,150,30); //x,y,w,h
        scientificNameLabel.setFont(font20);
        this.add(scientificNameLabel);
        
        //Scientific Name TextField
        scientificName = new JTextField();
        scientificName.setBounds(150,vPos,150,30); //x,y,w,h
        scientificName.setFont(font20);
        this.add(scientificName);
        
        vPos+=gap;
        
        //Text Area for data Display
        textArea = new JTextArea();
        textArea.setFont(font15);
        
        JScrollPane jsp = new JScrollPane(textArea);
        jsp.setBounds(350,60,300,450);
        this.add(jsp);
        
        updateTextArea();
        
        //Button
        addBtn = new JButton("Add Medicine");
        addBtn.setBounds(150,400,150,30); //x,y,w,h
        addBtn.setFont(font20);
        addBtn.setBackground(new Color(87,70,229));
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(this);
        this.add(addBtn);
        
        
        //Button
        deleteBtn = new JButton("Delete Medicine");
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
       Medicine m = medicines.getByCode(medicineCode.getText());
     if(m != null){
                medicines.remove(medicineCode.getText());
                JOptionPane.showMessageDialog(this,"Medicine Deleted");
            }
            else{
                JOptionPane.showMessageDialog(this,"Medicine Not Found","Warning",JOptionPane.ERROR_MESSAGE);
            }
            updateTextArea();
        }
        else if(e.getSource() == addBtn){
            System.out.println("Add Medicine Clicked");           
            Medicine m = new Medicine(medicineName.getText(), medicineCode.getText(), 
                                 expDate.getText(), 
								 Double.parseDouble(sellAmount.getText()));
            medicines.insert(m);
           // MedicineFileIO.addMedicine(m);
            updateTextArea();
        }
        else if(e.getSource() == backBtn){
            homepage.setVisible(true);
            this.dispose();
        }
        
    }
    public void updateTextArea(){
        textArea.setText(medicines.getAllMedicineAsString());
    }
}