
package Entity;
public class Membership{

// Private fields for encapsulation

	private int membershipNo ;
	private String validity;
	
	
	//default constructor
	public Membership(){
		System.out.println("******************");
	}
	
	  // Parameterized constructor
	public Membership(int membershipNo,String validity){
		setMembershipNo( membershipNo);
		setValidity(validity);
		
		
	}
	
	public void setMembershipNo(int membershipNo){
		this.membershipNo=membershipNo;
	}
	
	public int getMembershipNo(){
		return membershipNo;
	}
	public void setValidity(String validity){
		this.validity = validity;
	}
	public String getValidity(){return validity;}
	
	public void showDetails(){
		System.out.println("MEMBERSHIP No: "+membershipNo);
		System.out.println("Validity: "+validity);
		
	}
}