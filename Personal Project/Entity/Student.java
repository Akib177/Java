package Entity;
//Code for Student.java file
// Define a class named Student
public class Student {	
    // Private fields for encapsulation
    private String name;
    private String id;
    private int age;
    private float cgpa;
	
	private String bloodGroup;
	private StudentIdCard idCard;
	public static int studentCount=0;
	
    // Default constructor
    public Student() {
        System.out.println("E-Constructor");
		studentCount++;
    }
	

    // Parameterized constructor with name, id, age, and cgpa
    public Student(String name, String id, int age, float cgpa) {
		System.out.println("P-Constructor");
        // Set the values using setter methods
		setName(name);
        setId(id);
        setAge(age);
        setCgpa(cgpa);
		studentCount++;
    }
	
	// Parameterized constructor with name, id, age, and cgpa
    public Student(String name, String id, int age, float cgpa,StudentIdCard idCard) {
		System.out.println("P-Constructor");
        // Set the values using setter methods
		setName(name);
        setId(id);
        setAge(age);
        setCgpa(cgpa);
		this.idCard = idCard;
		studentCount++;
    }

	
	
    // Setter method for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method for name
    public String getName() {
        return name;
    }

    // Setter method for id
    public void setId(String id) {
        this.id = id;
    }

    // Getter method for id
    public String getId() {
        return id;
    }

    // Setter method for age with validation
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age should be positive");
        }
    }

    // Getter method for age
    public int getAge() {
        return age;
    }

    // Setter method for cgpa with validation
    public void setCgpa(float cgpa) {
        if (cgpa >= 0 && cgpa <= 4) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA");
        }
    }

    // Getter method for cgpa
    public float getCgpa() {
        return cgpa;
    }
	
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }
	public void setIdCard(StudentIdCard idCard){
		this.idCard = idCard;
	}
	public StudentIdCard getIdCard(){return idCard;}
	
    // Method to display student details
    public void showDetails() {
        System.out.println("------------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Blood Group: " + bloodGroup);
		
		if(idCard!=null){idCard.showDetails();}
		else{System.out.println("No Id Issued");}
		
		System.out.println("------------------");
    }
	
	public String getStudentAsString(){
		return  "------------------"+"\n"+
				"ID: " + id+"\n"+
				"Name: " + name+"\n"+
				"Age: " + age+"\n"+
				"CGPA: " + cgpa+"\n"+
				"------------------";
	}
	
	public static int getStudentCount(){
		return studentCount;
	}
}