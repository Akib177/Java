
package EntityList;
import Entity.*;
public class EmployeeList{
	private Employee employees[];

	public EmployeeList(){
		employees = new Employee[2];
	}

	public EmployeeList(int size){
		employees = new Employee[size];
	}

	public void Insert (Employee n){
		boolean flag = false ;
		for(int i=0; i<employees.length; i++){
			if (employees[i]== null){
				employees[i]=n;
				flag = true;
				break;
			}
		}
		
		if(flag){
			System.out.println("Employee Insert successfull.");
		}

		else {
			System.out.println("Employee Insert Failed!");
		}
	}
	
	public Employee getByName(String personName){
		Employee n= null;
		for(int i=0; i<employees.length; i++){
			if(employees[i]!= null){
				if(employees[i].getPersonName().equals(personName)){
					n=employees[i];
				break;
			    }
		    }
    	}
		return n;
	}	

	public Employee getByNumber(String mobileNumber){
		Employee n= null;
		for(int i=0; i<employees.length; i++){
			if(employees[i]!= null){
				if(employees[i].getMobileNumber().equals(mobileNumber)){
				n=employees[i];
				break;
			    }
		    }
    	}
		return n;
	}	

	public void Remove(String personName){
		boolean flag = false;

		for(int i=0; i<employees.length; i++){

			if(employees[i]!= null){

				if(employees[i].getPersonName().equals(personName)){
					employees[i]=null;
					flag= true;
					break;
				}

			}
		}

		if(flag){
			System.out.println("Employee Remove Successfull.");
		}

		else{
			System.out.println("No Employee Found.");
		}
	}
	
	public void showAll(){
		for(int i=0; i<employees.length; i++){
			if(employees[i]!= null){
				employees[i].showDetails();
			}

		}

	}
	public String getAllEmployeeAsString(){
		String c = "";
		for(int i=0;i<employees.length;i++){
			if(employees[i] != null){
				c+=employees[i].getEmployeeAsString()+"\n";
			}
		}
		return c;
	}

}	


