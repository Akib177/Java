import java.util.Scanner;
public class Start{
	public static void main(String args[]){
		Scanner scNum = new Scanner(System.in); //any next method
		Scanner scStr = new Scanner(System.in); //nextLine
		
		int size;
		System.out.print("Enter Number of Student: ");
		size = scNum.nextInt();
		Student students[] = new Student[size];
		for(int i=0;i<students.length;i++){
			Student s = new Student();
			System.out.print("Enter Student Name: ");
			s.setName(scStr.nextLine());
			System.out.print("Enter Student ID: ");
			s.setId(scStr.nextLine());
			System.out.print("Enter Student Age: ");
			s.setAge(scNum.nextInt());
			System.out.print("Enter Student CGPA: ");
			s.setCgpa(scNum.nextFloat());
			students[i] = s;
		}
		
		for(int i=0;i<students.length;i++){
			students[i].showDetails();
		}
	}
}