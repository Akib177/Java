package File;
import java.util.*;
import java.io.*;
import Entity.*;
import EntityList.*;

public class FileIO{
	public static boolean checkUser(String uname, String upass){
		boolean valid = false;
		try{
			Scanner sc = new Scanner(new File("./File/users.txt"));
			while(sc.hasNextLine()){
				String data[] = sc.nextLine().split(";");
				if(uname.equals(data[0]) && upass.equals(data[1])){
					valid = true;
					break;
				}
			}
			sc.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
		return valid;
	}
	
	public static void addUser(String uname, String upass){
		try{
			FileWriter fw = new FileWriter(new File("./File/users.txt"),true);
			fw.write(uname+";"+upass+"\n");
			fw.flush();
			fw.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
	}
	public static void addStudent(Student s){
		try{
			FileWriter fw = new FileWriter(new File("./File/students.txt"),true);
			fw.write(s.getName()+";"+s.getId()+";"+s.getAge()+";"+s.getCgpa()+"\n");
			fw.flush();
			fw.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
	}
	
	public static void loadAllStudents(StudentList students){
		try{
			Scanner sc = new Scanner(new File("./File/students.txt"));
			while(sc.hasNextLine()){
				String data[] = sc.nextLine().split(";");
				
				Student s = new Student(data[0],data[1],
								Integer.parseInt(data[2]),
								Float.parseFloat(data[3]));
								
				students.insert(s);
			}
			sc.close();
		}
		catch(Exception e){
			System.out.println("File Not Found");
		}
		
	}
	
}