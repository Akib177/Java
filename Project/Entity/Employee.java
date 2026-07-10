
package Entity;
public class Employee{
    private String personName;
	private String mobileNumber;
	private String address;
    private String employeeId;
    private String gender;
    private int age;
 

    public Employee() {}

    public Employee(String personName, String mobileNumber, String address, String employeeId, String gender, int age ) {
         setPersonName(personName);
         setMobileNumber(mobileNumber);
         setAddress(address);
         setEmployeeId(employeeId);
         setGender(gender);
         setAge(age);
        

    }


	public void setPersonName(String personName){
		this.personName=personName;
	}
    public String getPersonName(){
	return personName;
    }

	public void setMobileNumber(String mobileNumber){
		this.mobileNumber=mobileNumber;
	}
    public String  getMobileNumber(){
	return mobileNumber;
    }

	public void setAddress(String address){
		this.address=address;
	}
    public String getAddress(){
	return address;
    }


    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
    public String getEmployeeId() {
        return employeeId;
    }


    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getGender() {
        return gender;
    }


    public void setAge(int age){
		if (age<0){
			System.out.println("Age Should Be Positive Number.");
		}
		else{
			this.age=age;
		}
	}
    public int getAge(){
		return age;
	}


  

    public void showDetails() {

        System.out.println("_____________");
        System.out.println(" NAME : "+personName);
        System.out.println("PHONE NUMBER : "+mobileNumber);
        System.out.println("ADDRESS : "+address);
        System.out.println("EMPLOYEE ID: " + employeeId);
        System.out.println("GENDER: " + gender);
        System.out.println("AGE: " + age);
       
    }
	
	 public String getEmployeeAsString(){
		return  "------------------"+"\n"+
				"Name: " +personName+"\n"+
				"Mobile Number: " + mobileNumber+"\n"+
				"Address: " + address+"\n"+
				"EMPLOYEE ID: " + employeeId+"\n"+
					"GENDER: " + gender+"\n"+
					"AGE: " + age+"\n"+
				"------------------";
	}
	
	
	
	
	

}