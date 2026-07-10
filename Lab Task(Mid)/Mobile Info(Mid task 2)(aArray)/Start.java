import java.util.Scanner;
public class Start{
public static void main(String [] args){
	
	    Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
		int size;
		System.out.println("Enter the number of mobile users: ");
		size = scNum.nextInt();
	
	
	Mobile mobiles[] = new Mobile [size];
	
	for (int i=0; i<mobiles.length; i++){
		Mobile m= new Mobile();
			System.out.print("Enter person name: ");
	    m.setmobileOwnerName(scStr.nextLine());
			System.out.print("Enter number: ");
		m.setmobileNumber(scStr.nextLine());
			System.out.print("Enter balance: ");
		m.setmobileBalance(scNum.nextDouble());
			System.out.print("Enter OS name: ");
	    m.setmobileOSName(scStr.nextLine());
			System.out.print("Enter lock status: ");
		m.setlock(scStr.nextBoolean());
		
    m.showDetails();
		System.out.print("Enter recharge amount: ");
	m.recharge(scNum.nextFloat());
	System.out.print("Enter time duration and cost per minute: ");
	m.adjustAfterCall(scNum.nextFloat(), scNum.nextFloat());
	mobiles[i] = m;
	
	}
	
	
    }

}