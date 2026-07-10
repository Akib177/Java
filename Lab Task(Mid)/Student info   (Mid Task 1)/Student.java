class Student {
	public String name = "";
	public String id="";
	private int age ;
	public float cgpa=0.0f; // 'f' is leteral 
	
	public Student (){
		System.out.println("E-Constructor");
	}
	
	public Student (String name , String id, int age, float cgpa){
		
		setName(name);
		setAge(age);
		setId(id);
		setCgpa(cgpa);
	}
		public void setName(String name) {
       this.name = name;
	}
    public String getName() {
      return name;
    }
	
    public void setId(String id){
		this.id=id;
	}
	public String getId(){
		return id;
	}
	public void setAge ( int age){
		if ( age>0){
		this.age = age ;
		}
		else {
			System.out.println ("Age should be positive");
		}
	}
	public int getAge (){
		return age ;
	}
	public void setCgpa(float cgpa) {
      if (cgpa >= 0 && cgpa <= 4) {
      this.cgpa = cgpa;
 } 
    else {
 System.out.println("Invalid CGPA");
    }
 }
    public float getcgpa(){
     return cgpa;
   }
	public void showDetails (){
      System.out.println("Student name: "+name);
	  System.out.println("Student ID: "+id);
	  System.out.println("Age:" +age);
	  System.out.println("CGPA: "+cgpa);
	  
	}
}