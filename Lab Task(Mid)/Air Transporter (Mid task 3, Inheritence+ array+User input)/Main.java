import java.util.Scanner;
public class Main{
	public static void main(String[] args){
		
			Scanner scStr= new Scanner(System.in);
			Scanner scNum= new Scanner(System.in);
        int size1 ;
		System.out.print("Enter the number of passenger air liner: ");
		size1=scNum.nextInt();
		
		PassengerAirliner PassengerAirliners[] = new PassengerAirliner[size1];	
		
		for (int i=0; i<PassengerAirliners.length; i++){
			
			PassengerAirliner p = new PassengerAirliner();
			System.out.print("Enter the manufacturer company name: ");
			p.setManufacturer(scStr.nextLine());
			System.out.print("Enter the max altitude: ");
            p.setMaxAltitude(scNum.nextFloat());
            System.out.print("Enter the max speed: ");			
	     	p.setMaxSpeed(scNum.nextFloat());
			System.out.print("Enter the passenger capacity: ");
			p.setPassengerCapacity ( scNum.nextInt());
			p.showDetails(); 
			PassengerAirliners[i]=p;
		}
		 int size2 ;
		System.out.print("Enter the number of cargo air liner: ");
		size2=scNum.nextInt();
		CargoAirliner CargoAirliners[]=new CargoAirliner[size2];
		
	    for (int i=0; i<CargoAirliners.length; i++){
				
		    CargoAirliner c = new CargoAirliner();
		    System.out.print("Enter the manufacturer company name: ");
	    	c.setManufacturer(scStr.nextLine());
		    System.out.print("Enter the max altitude: ");
	    	c.setMaxAltitude(scNum.nextFloat());
            System.out.print("Enter the max speed: ");		
		    c.setMaxSpeed(scNum.nextFloat());
	    	System.out.print("Enter the max cargo weight: ");
		    c.setmaxCargoWeight(scNum.nextInt());
	    	c.showDetails();
	    	CargoAirliners[i]=c;
		}
	}
}