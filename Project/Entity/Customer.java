
package Entity;
public class Customer  {
	
	// Private fields for encapsulation
	private String personName;
	private String mobileNumber;
	private String address;
	
	private int age;
	private Membership membership;
	
	
	
	//default constructor
	public Customer (){
		System.out.println("******************");
	}
	
	  // Parameterized constructor with name, mobileNumber,  and address
  public Customer(String personName,String mobileNumber,String address,int age){
	
	   // Set the values using setter methods
	  setPersonName(personName);
	  setMobileNumber(mobileNumber);
	  setAddress(address);
	  setAge(age);
	 
  }
	
	
		
	  // Parameterized constructor with name, mobileNumber,  and address, membership
  public Customer(String personName,String mobileNumber,String address,int age,Membership membership){
	System.out.println("*************");
	
	  // Set the values using setter methods
	  setPersonName(personName);
	  setMobileNumber(mobileNumber);
	  setAddress(address);
	   setAge(age);
	  
	  this.membership=membership;
	  
  }
		
	  
	
	
	public void setPersonName(String personName){
		this.personName=personName;
	}
	
	public void setMobileNumber(String mobileNumber){
		this.mobileNumber=mobileNumber;
	}
	public void setAddress(String address){
		this.address=address;
	}

     public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age should be positive");
        }
    }
	
	
	
	
    public String getPersonName(){
	return personName;
    }

    public String  getMobileNumber(){
	return mobileNumber;
    }
    public String getAddress(){
	return address;
	
    }
	  public int getAge() {
        return age;
    }
	
	
	
	public void setMembership(Membership membership){
		this.membership = membership;
	}
	public Membership getMembership(){return membership;
	}
	
	
	
	
	
	/*public Double payAmount(double totalMedicine){
		double totalAmount=buyamount*totalMedicine;
		return totalAmount;
	System.out.println("NET PAYABLE AMOUNT :"+totalAmount);	
	
	}
	
	public void exchangeAmount(double cashPayment){
		
	if(cashPayment>totalAmount){
		double exchange=cashPayment-totalAmount;
	System.out.println("EXCHANGE MONEY :"+exchange);	
	}
	else if (cashPayment<totalAmount){
		double exchange=totalAmount-cashPayment;
		System.out.println("MORE PAYABLE :"+exchange);
		
	}
	
	else{
		System.out.println("NO EXCHANGE :");
	}
	}
	*/
	
 
 public void showDetails(){
	 
	 System.out.println("_______________");
	 System.out.println(" NAME : "+personName);
	 System.out.println("PHONE NUMBER : "+mobileNumber);
	 System.out.println("ADDRESS : "+address);
	 System.out.println("Customer age : "+age);
	 
	 
	 
	 
	 if(membership!=null){
		 
		 membership.showDetails();
	 
	 }
		else{
			System.out.println("No membership");
			}
		
		System.out.println("------------------");
	 
 }
 
 public String getCustomerAsString(){
		return  "------------------"+"\n"+
				" Membership: " +  membership+"\n"+
				"Name: " +personName+"\n"+
				"Mobile Number: " + mobileNumber+"\n"+
				"Address: " + address+"\n"+
				"Customer age: " + age+"\n"+
				
				
				"------------------";
	}
 

}