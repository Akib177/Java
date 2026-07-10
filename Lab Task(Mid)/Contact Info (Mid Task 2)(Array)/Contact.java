public class Contact{
	
	private String personName;
	private String personId;
	private int age ;
	private String mobileNumber;
	private char gender;
	
	public Contact (){
		System.out.println("E-Constructor");
	}
	
	public Contact(String personName,String personId, String mobileNumber,int age,char gender ){
		
		setpersonName(personName);
		setpersonId(personId);
		setmobileNumber(mobileNumber);
		setage(age);
		setgender(gender);
	}
	public void setpersonName(String personName){
		this.personName=personName;
	}
	public String getpersonName(){
		return personName;
	}
	public void setpersonId(String personId){
		this.personId=personId;
	}
	public String getpersonId(){
		return personId;
	}
	public void setage(int age){
		if (age<0){
			System.out.println("Age should be positive");
		}
		else{
			this.age=age;
		}
	}
	public int getage(){
		return age;
	}
	public void setmobileNumber(String mobileNumber){
		this.mobileNumber=mobileNumber;
	}
	public String getmobileNumber(){
		return mobileNumber;
	}
	public void setgender(char gender){
		this.gender=gender;
	}
	
	public void showOperator(){
		if(mobileNumber.startsWith("013") || mobileNumber.startsWith("017")){
			System.out.println("Mobile Operator: GP");
		}
		else if(mobileNumber.startsWith("015")){
			System.out.println("Mobile Operator: T-Talk");
		}
		else if(mobileNumber.startsWith("016")){
			System.out.println("Mobile Operator: Airtel");
		}
		else if(mobileNumber.startsWith("018")){
			System.out.println("Mobile Operator: Robi");
		}
		else if(mobileNumber.startsWith("019")){
			System.out.println("Mobile Operator: BanglaLink");
		}
		else{
			System.out.println("Invalid mobile oparator");
		}
	}

	public void showDetails (){
		System.out.println("Person name: "+ personName);
		System.out.println("Person ID: "+ personId);
		System.out.println("Age: "+ age);
		System.out.println("Mobile number: "+ mobileNumber);
		System.out.println("Gender: "+ gender);
	}	
}