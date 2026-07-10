
package Files;
import java.util.*;
import java.io.*;
import Entity.*;
import EntityList.*;



public class EmployeeFileIO{
public static void addEmployee(Employee c){
		try{
			FileWriter fw = new FileWriter(new File("./Files/employees.txt"),true);
			fw.write(c.getPersonName()+";"+c.getMobileNumber()+";"+c.getAddress()+";"+c.getEmployeeId()+";"+c.getGender()+";"+c.getAge()+"\n");
			fw.flush();
			fw.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
	}



public static void loadAllEmployees(EmployeeList employees){
		try{
			Scanner sc = new Scanner(new File("./Files/employees.txt"));
			while(sc.hasNextLine()){
				String data[] = sc.nextLine().split(";");
				
				Employee c = new Employee(data[0],data[1], data[2],data[3],data[4],
								Integer.parseInt(data[5]));
								
				employees.Insert(c);
			}
			sc.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
		
	}

}	