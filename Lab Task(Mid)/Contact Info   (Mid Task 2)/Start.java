import java.util.Scanner;
public class Start{
	public static void main(String [] args){
		Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
		
		Contact c1 = new Contact();
		
		c1.setpersonName(scStr.nextLine());
		c1.setpersonId(scStr.nextLine());
		c1.setmobileNumber(scStr.nextLine());
		c1.setage(scNum.nextInt());
		c1.setgender(scStr.nextLine().charAt(0));
		
		
		
		Contact c2 = new Contact();
		c2.setpersonName(scStr.nextLine());
		c2.setpersonId(scStr.nextLine());
		c2.setmobileNumber(scStr.nextLine());
		c2.setage(scNum.nextInt());
		c2.setgender(scStr.nextLine().charAt(0));
		
		Contact c3 = new Contact();
		c3.setpersonName(scStr.nextLine());
		c3.setpersonId(scStr.nextLine());
		c3.setmobileNumber(scStr.nextLine());
		c3.setage(scNum.nextInt());
		c3.setgender(scStr.nextLine().charAt(0));
		
		Contact c4 = new Contact();
		c4.setpersonName(scStr.nextLine());
		c4.setpersonId(scStr.nextLine());
		c4.setmobileNumber(scStr.nextLine());
		c4.setage(scNum.nextInt());
		c4.setgender(scStr.nextLine().charAt(0));
		
		
		
		c1.showDetails();
		c1.showOperator();
		c2.showDetails();
		c2.showOperator();
		c3.showDetails();
		c3.showOperator();
		c4.showDetails();
		c4.showOperator();

	}
}