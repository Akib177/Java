package Files;
import java.util.*;
import java.io.*;
import Entity.*;
import EntityList.*;


public class MedicineFileIO{


public static void addMedicine(Medicine s){
		try{
			FileWriter fw = new FileWriter(new File("./Files/medicines.txt"),true);
			fw.write(s.getmedicineName()+";"+s.getmedicineCode()+";"+s.getsellamount()+";"+s.getmedicineexpdate()+"\n");
			fw.flush();
			fw.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
	}



public static void loadAllMedicines(MedicineList medicines){
		try{
			Scanner sc = new Scanner(new File("./Files/medicines.txt"));
			while(sc.hasNextLine()){
				String data[] = sc.nextLine().split(";");
				
				Medicine s= new Medicine(data[0],data[1],
								
								data[3],Integer.parseInt(data[2]));
								
				medicines.insert(s);
			}
			sc.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
		
	}
}	