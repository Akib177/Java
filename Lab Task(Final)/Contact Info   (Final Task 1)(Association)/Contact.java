public class Contact{
	
	private String personName;
	private String personId;
	private int age ;
	private String mobileNumber;
	private char gender;
	
	public Contact (){
	}
	
	public Contact(String personName,String personId, String mobileNumber,int age,char gender ){
		
		setPersonName(personName);
		setPersonId(personId);
		setMobileNumber(mobileNumber);
		setAge(age);
		setGender(gender);
	}
	public void setPersonName(String personName){
		this.personName=personName;
	}
	public String getPersonName(){
		return personName;
	}
	public void setPersonId(String personId){
		this.personId=personId;
	}
	public String getPersonId(){
		return personId;
	}
	public void setAge(int age){
		if (age<0){
			System.out.println("Age should be positive");
		}
		else{
			this.age=age;
		}
	}
	public int getAge(){
		return age;
	}
	public void setMobileNumber(String mobileNumber){
		this.mobileNumber=mobileNumber;
	}
	public String getMobileNumber(){
		return mobileNumber;
	}
	public void setGender(char gender){
		this.gender=gender;
	}
	public char getGender(){
		return gender;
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