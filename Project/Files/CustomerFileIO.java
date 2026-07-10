
package Files;
import java.util.*;
import java.io.*;
import Entity.*;
import EntityList.*;



public class CustomerFileIO{
public static void addCustomer(Customer c){
		try{
			FileWriter fw = new FileWriter(new File("./Files/customers.txt"),true);
			fw.write(c.getPersonName()+";"+c.getMobileNumber()+";"+c.getAddress()+";"+c.getAge()+"\n");
			fw.flush();
			fw.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
	}



public static void loadAllCustomers(CustomerList customers){
		try{
			Scanner sc = new Scanner(new File("./Files/customers.txt"));
			while(sc.hasNextLine()){
				String data[] = sc.nextLine().split(";");
				
				Customer c = new Customer(data[0],data[1], data[2],
								Integer.parseInt(data[3]));
								
				customers.insert(c);
			}
			sc.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
		
	}

}	