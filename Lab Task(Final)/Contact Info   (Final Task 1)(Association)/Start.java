import java.util.Scanner;
public class Start{
	public static void main(String [] args){
		Scanner scNum = new Scanner(System.in);
		Scanner scStr = new Scanner(System.in);
		
		ContactList contacts= new ContactList(100);
		System.out.println("=== Welcome to Contact Management System ===");
		
		while(true){
			System.out.println("1. Show Available Contact ");

	    	System.out.println("2. Insert a New Contact");
			System.out.println("3. Show a Contact ");
			System.out.println("4. Delete a Contact");
			System.out.println("5. Search a Contact By Name");
			System.out.println("6. Search a Contact By Number");
			System.out.println("7. Update a Contact");
			System.out.println("0. Exit");
			System.out.println("Enter an option.");
			int option=scNum.nextInt();
			if(option==0){
				break;
			}
			else if (option==1){
				contacts.showAll();
			}
			else if(option==2){
		      Contact c=new Contact();
	 		  System.out.print("Enter person name: ");
	          c.setPersonName(scStr. nextLine());
			  System.out.print("Enter person ID: ");
	    	  c.setPersonId(scStr.nextLine());
			  System.out.print("Enter mobile number: ");
	    	  c.setMobileNumber(scStr.nextLine());
			  System.out.print("Enter age: ");
		      c.setAge(scNum.nextInt());
			  System.out.print("Enter gender: ");
		      c.setGender(scNum.next().charAt(0));
		   
			  contacts.Insert(c);
			
		    }
			else if(option==3){
				System.out.print("Enter contact to show: ");
				String mobileNumber= scStr.nextLine();
				Contact tempC = contacts.getByNumber(mobileNumber);
				if(tempC!=null){
					tempC.showDetails();
				}
				else{
					System.out.println("No contact found!!");
				}
			}
			else if(option==4){
				System.out.print("Enter a contact to delete: ");
				String mobileNumber=scStr.nextLine();
				contacts.Remove(mobileNumber);
			}
			else if (option==5){
				System.out.print("Enter name to search a contact: ");
				String personName=scStr.nextLine();
				Contact tempC= contacts.getByName(personName);
				if(tempC!=null){
					tempC.showDetails();
				}
				else {
					System.out.println("No contact found by this name.");
				}
				
			}
			else if(option==6){
				System.out.print("Enter contact to search: ");
				String mobileNumber= scStr.nextLine();
				Contact tempC = contacts.getByNumber(mobileNumber);
				if(tempC!=null){
					tempC.showDetails();
				}
				else{
					System.out.println("No contact found!!");
				}
			}
			else if(option==7){
				System.out.println("Enter a number that you want to update name or number!");
				
				String mobileNumber= scStr.nextLine();
				Contact tempC = contacts.getByNumber(mobileNumber);
				if(tempC!=null){
					tempC.showDetails();
				}
				else{
					System.out.println("No contact found!!");
				}
				
				System.out.println("press 1 for Update name.");
				System.out.println("press 2 for Update number.");
				int option1=scNum.nextInt();
				if(option1==1){
					System.out.print("Enter old name:");
					
					String personName=scStr.nextLine();
					 tempC = contacts.getByName(personName);
					 if(tempC!=null){
						tempC.showDetails();
						System.out.print("Enter a new name: ");
						String gg=scStr.nextLine();
						System.out.print("Name successfully updated.. ");
						tempC.setPersonName(gg);
						tempC.showDetails();
					 } 
					 else{
						System.out.println("Update Error!!");
					 }
					 
					
				}
				else if (option1==2){
					System.out.print("Enter old number:");
					
					String personNumber=scStr.nextLine();
					 tempC = contacts.getByNumber(personNumber);
					 if(tempC!=null){
						tempC.showDetails();
						System.out.print("Enter a new number: ");
						String kk=scStr.nextLine();
						ystem.out.print("Number successfully updated.. ");

						tempC.setMobileNumber(kk);
						tempC.showDetails();
					 }
					 else{
						System.out.println("Update Error!!");
					 }
			    }
				    else {
					System.out.println("Invalid option!");
					break;
				    }
			}
			
			else{
				System.out.println("Invalid option!");
			}

    	}
    }
}