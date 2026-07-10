
package EntityList;
import Entity.*;
public class CustomerList{
	
	private Customer customers[];
	public CustomerList(){
		customers=new Customer[5];
	}
	
	
	public CustomerList(int size){
	customers=new Customer[size];	
	}
	
	public void insert(Customer c){
		boolean flag =false ;
		for(int i=0;i<customers.length;i++){
			if(customers[i]==null){
				customers[i] = c;
				flag = true;
				break;
		}
		}
		if(flag){System.out.println("Members are Inserted Successfully ");}
		else{System.out.println("Member Insertion Failed !!");}
	}
	
	public Customer getByPersonName(String personName){
	Customer c  = null;
		for(int i=0;i<customers.length;i++){
			if(customers[i]!=null){
				if(customers[i].getPersonName().equals(personName)){
					c = customers[i];
					break;
				}
			}
		}
		return c;
}
public Customer getByMobileNumber(String mobileNumber){
	Customer c = null;
		for(int i=0;i<customers.length;i++){
			if (customers[i] != null){
				if(customers[i].getMobileNumber().equals(mobileNumber)){
					c = customers[i];
					break;
				}
			}
		}
		return c;
}





public void remove (String personName){
	boolean flag =false ;
		for(int i=0;i<customers.length;i++){
			if(customers[i]!=null){
				if (customers[i]. getPersonName().equals(personName)){
				customers[i] = null;
				flag = true;
				break;
		}
		}
		}
		
		if(flag){
			System.out.println("Members are removed Successfully ");
			}
		else{
			System.out.println("No Member found with this name !!");
			}
}

public void showAll(){
	for (int i=0;i<customers.length;i++)
		if(customers[i]!=null){
			customers[i].showDetails();
			//customers[i].payAmount();
			//customers[i].exchangeAmount();
		}
	}
	
	public String getAllCustomerAsString(){
		String c = "";
		for(int i=0;i<customers.length;i++){
			if(customers[i] != null){
				c+=customers[i].getCustomerAsString()+"\n";
			}
		}
		return c;
	}
    }


	
	