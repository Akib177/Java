import java.util.Scanner;
public class Start{
public static void main(String [] args){
	
	    Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
		
	
	
	Mobile m1 = new Mobile ();
	    m1.setmobileOwnerName(scStr.nextLine());
		m1.setmobileNumber(scStr.nextLine());
		m1.setmobileBalance(scNum.nextDouble());
	    m1.setmobileOSName(scStr.nextLine());
		m1.setlock(scStr.nextBoolean());
		
	Mobile m2 = new Mobile ();
	    m2.setmobileOwnerName(scStr.nextLine());
		m2.setmobileNumber(scStr.nextLine());
		m2.setmobileBalance(scNum.nextDouble());
	    m2.setmobileOSName(scStr.nextLine());
		m2.setlock(scStr.nextBoolean());
		
	Mobile m3	= new Mobile ();
	    m3.setmobileOwnerName(scStr.nextLine());
		m3.setmobileNumber(scStr.nextLine());
		m3.setmobileBalance(scNum.nextDouble());
	    m3.setmobileOSName(scStr.nextLine());
		m3.setlock(scStr.nextBoolean());
		
	Mobile m4 = new Mobile ();
	    m4.setmobileOwnerName(scStr.nextLine());
		m4.setmobileNumber(scStr.nextLine());
		m4.setmobileBalance(scNum.nextDouble());
	    m4.setmobileOSName(scStr.nextLine());
		m4.setlock(scStr.nextBoolean());
		
	
	
	
	m1.showDetails();
	m1.recharge(50);
	m1.adjustAfterCall(20,1);
	
	m2.showDetails();
	m2.recharge(20);
	m2.adjustAfterCall(45,1);
	
	m3.showDetails();
	m3.recharge(45);
	m3.adjustAfterCall(4,0.25);
	
    m4.showDetails();
	m4.recharge(56);
	m4.adjustAfterCall(9,0.41);
	
	
	
	
	
	
	
}

}