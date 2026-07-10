public class Mobile{
	
	private String mobileOwnerName;
	private String mobileNumber;
	private double mobileBalance;
	private String mobileOSName;
	private boolean lock;
	
	public Mobile (){
		System.out.println("E-Constructor");
	}
	public Mobile (String mobileOwnerName, String mobileNumber,double mobileBalance, String mobileOSName, boolean lock){
		
		setmobileOwnerName(mobileOwnerName);
		setmobileNumber(mobileNumber);
		setmobileBalance(mobileBalance);
	    setmobileOSName(mobileOSName);
		setlock(lock);
	}
	public void setmobileOwnerName(String mobileOwnerName){
		this.mobileOwnerName=mobileOwnerName;
	}
	public String getmobileOwnerName(){
		return mobileOwnerName;
	}
	public void setmobileNumber(String mobileNumber){
		this.mobileNumber=mobileNumber;
	}
	public String getmobileNumber(){
		return mobileNumber;
	}
	public void setmobileBalance(double mobileBalance){
		this.mobileBalance=mobileBalance;
	}
	public double getmobileBalance (){
		return mobileBalance;
	}
	public void setmobileOSName(String mobileOSName){
		this.mobileOSName=mobileOSName;
	}
	public String getmobileOSName(){
		return mobileOSName;
	}
	public void setlock(boolean lock){
		this.lock=lock;
	}
	public boolean getlock(){
		return lock;
	}
	 public void recharge(double amount) {
        if (lock == false) {
            mobileBalance += amount;
            System.out.println("Recharge successful! New balance: " + mobileBalance);
        } 
		else {
            System.out.println("Cannot recharge. Mobile is locked.");
        }
    }
	public void adjustAfterCall(double timeDuration, double costPerMinute){
		if (lock == false){
			double callCost = timeDuration * costPerMinute;
			System.out.println("Call Cost: "+ callCost);
			if(callCost<=mobileBalance){
				mobileBalance -= callCost;
				System.out.println("Call possible .New Balance: "+ mobileBalance);
			}
			else{
				System.out.println("Insufficient Balance!!!");
			}
		}
		else {
			System.out.println("Mobile is locked!!");
		}
			
		}
		public void showDetails(){
			System.out.println("***************");
		if(lock == false){
			System.out.println("***************");
			System.out.println("Mobile Owner: "+mobileOwnerName);
			System.out.println("Mobile Number: "+mobileNumber);
			System.out.println("Mobile Balance: "+ mobileBalance);
			System.out.println("Mobile OS: "+mobileOSName);
			System.out.println("Lock Status. (Locked or Unlocked?  Ans: "+ lock);
			System.out.println("****************");
		}
	
		else{
			System.out.println("Phone is locked..");

		}
	}
}
	
	