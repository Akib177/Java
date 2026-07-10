import java.util.Scanner;
public class Start {
	public static void main(String []args){
		Scanner scStr=new Scanner(System.in);
		Scanner scNum=new Scanner(System.in);
		int size;
		System.out.print("Enter the number of Contacts:");
		size=scNum.nextInt();
		
		    Contact contacts[]= new Contact[size];
			
			for (int i=0;i<contacts.length;i++){
				
			Contact c=new Contact();
			System.out.print("Enter person name: ");
		c.setpersonName(scStr. nextLine());
			System.out.print("Enter person ID: ");
		c.setpersonId(scStr.nextLine());
			System.out.print("Enter mobile number: ");
		c.setmobileNumber(scStr.nextLine());
			System.out.print("Enter age: ");
		c.setage(scNum.nextInt());
			System.out.print("Enter gender: ");
		c.setgender(scNum.next().charAt(0));
		contacts [i]=c;
		    contacts [i].showOperator();
			contacts [i].showDetails();
			
			}
    }
}