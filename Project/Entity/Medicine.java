
package Entity;
public class Medicine{
	
	private String medicineName;
	private String medicineCode;
	private double sellamount ;
	private String medicineexpdate;
	
	
	public Medicine (){
		System.out.println("E-Constructor");
	}
	
	public Medicine(String medicineName,String medicineCode, String medicineexpdate,double sellamount ){
		
		setmedicineName(medicineName);
		setmedicineCode(medicineCode);
		setexpdate(medicineexpdate);
		setsellamount(sellamount);
		
	}
	public void setmedicineName(String medicineName){
		this.medicineName=medicineName;
	}
	public String getmedicineName(){
		return medicineName;
	}
	public void setmedicineCode(String medicineCode){
		this.medicineCode=medicineCode;
	}
	public String getmedicineCode(){
		return medicineCode;
	}
	public void setsellamount(double sellamount){
		if (sellamount<0){
			System.out.println("Sellamount should be positive");
		}
		else{
			this.sellamount=sellamount;
		}
	}
	public double getsellamount(){
		return sellamount;
	}
	public void setexpdate(String medicineexpdate){
		this.medicineexpdate=medicineexpdate;
	}
	public String getmedicineexpdate(){
		return medicineexpdate;
	}
	
	public void showDetails (){
		System.out.println("Medicine name: "+ medicineName);
		System.out.println("Medicine CODE: "+ medicineCode);
		System.out.println("Sellamount: "+ sellamount);
		System.out.println("Medicine number: "+ medicineexpdate);
	
	}	
	public String getMedicineAsString(){
		return  "--------------"+"\n"+

                 "ID: "+ medicineCode+"\n"+ 

                 "Name: "+ medicineName+"\n"+
                  "sell amount: "+ sellamount+"\n"+

                  "Exp Date: "+ medicineexpdate+"\n"+
				 

                  "---------------";

}


}

