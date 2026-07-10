public class ContactList{
	private Contact contacts[];
	
	public ContactList(){
		contacts = new Contact[2];
	}
	public ContactList(int size){
		contacts = new Contact[size];
	}
	public void Insert (Contact c){
		boolean flag = false ;
		for(int i=0; i<contacts.length; i++){
			if (contacts[i]==null){
				contacts [i]=c;
				flag = true;
				break;
			}
		}
		
		if(flag){
			System.out.println("Contact insert successfully.");
		}
		else {
			System.out.println("Contact insertion failed!!");
		}
	}
	
	public Contact getByName(String personName){
		Contact c=null;
		for(int i=0; i<contacts.length; i++){
			if(contacts[i]!=null){
				if(contacts[i].getPersonName().equals(personName)){
				c=contacts[i];
				break;
			    }
		    }
    	}
		return c;
	}	
	public Contact getByNumber(String mobileNumber){
		Contact c=null;
		for(int i=0; i<contacts.length; i++){
			if(contacts[i]!=null){
				if(contacts[i].getMobileNumber().equals(mobileNumber)){
				c=contacts[i];
				break;
			    }
		    }
    	}
		return c;
	}	
	public void Remove(String mobileNumber){
		boolean flag = false;
		for(int i=0; i<contacts.length; i++){
			if(contacts[i]!=null){
				if(contacts[i].getMobileNumber().equals(mobileNumber)){
					contacts[i]=null;
					flag= true;
					break;
				}
			}
		}
		if(flag){
			System.out.println("Contact remove successfully.");
		}
		else{
			System.out.println("No Contact found");
		}
	}
	
	public void showAll(){
		for(int i=0; i<contacts.length; i++){
			if(contacts[i]!=null){
				contacts[i].showDetails();
			}
		}
	}
}	
	
