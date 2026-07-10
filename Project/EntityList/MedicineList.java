
package EntityList;
import Entity.*;
import java.util.Scanner;
public class MedicineList{
	private Medicine medicines[];
	public MedicineList(){
		medicines = new Medicine[5];
	}
	public MedicineList(int size){
		medicines = new Medicine[size];
	}
	
	public void insert(Medicine s){
		boolean flag = false;
		for(int i=0;i<medicines.length;i++){
			if(medicines[i]==null){
				medicines[i] = s;
				flag = true;
				break;
			}
		}
		if(flag){System.out.println("Medicine info Inserted Successfully ");}
		else{System.out.println("Medicine info Insertion Failed !!");}
	}
	
	public Medicine getByName(String medicineName){
		Medicine s = null;
		for(int i=0;i<medicines.length;i++){
			if(medicines[i]!=null){
				if(medicines[i].getmedicineName().equals(medicineName)){
					s = medicines[i];
					break;
				}
			}
		}
		return s;
	} 
/*	public Medicine getByscientificname(String scientificname){
		Medicine s = null;
		for(int i=0;i<medicines.length;i++){
			if(medicines[i]!=null){
				if(medicines[i].getscientificname().equals(scientificname)){
					s = medicines[i];
					
					break;
				}
			}
		}
		
					return s;
	}*/
		public Medicine getByCode(String medicineCode){
		Medicine s = null;
		for(int i=0;i<medicines.length;i++){
			if(medicines[i]!=null){
				if(medicines[i].getmedicineCode().equals(medicineCode)){
					s = medicines[i];
					break;
				}
			}
		}
		return s;
	}

				public Medicine getBynewmedicineName(String medicineName){
		Medicine s = null;
		for(int i=0;i<medicines.length;i++){
			if(medicines[i]!=null){
				if(medicines[i].getmedicineName().equals(medicineName)){
					s = medicines[i];
					break;
				}
			}
		}
		return s;
	}
	public void remove(String medicineCode){
		boolean flag = false;
		for(int i=0;i<medicines.length;i++){
			if(medicines[i]!=null){
				if(medicines[i].getmedicineCode().equals(medicineCode)){
					medicines[i] = null;
					flag = true;
					break;
				}
			}
		}
		if(flag){System.out.println("Medicine info Removed Successfully ");}
		else{System.out.println("No Medicine info Found With this Code !!");}
	}
	
	public void showAll(){
		for(int i=0;i<medicines.length;i++){
			if(medicines[i]!=null){
				medicines[i].showDetails();
		}}
		for(int i=0;i<medicines.length;i++){
	if (medicines[i]==null){
			System.out.println("yet no data has been inserted");}
			break;
	
}
	}
	public String getAllMedicineAsString(){
		String s = "";

for(int i=0;i<medicines.length;i++){

if(medicines[i] != null){ 
s+=medicines[i].getMedicineAsString()+"\n";}
}
return s;
} 
}
