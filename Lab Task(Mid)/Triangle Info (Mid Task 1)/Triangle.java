public class Triangle{
	
	private int x;
	private int y;
	private int z;
	
	public Triangle (){
		System.out.println("E-Constructor");
	}
	public Triangle(int x,int y,int z){
		setX(x);
        setY(y);
		setZ(z);
	}
	public void setX(int x){
		if (x>=0){
			this.x=x;
	System.out.println("Valid");
	}
	}
		
		public void setY(int y){
			if (y>=0){
				this.y=y;
				
	System.out.println("Valid");
	}
	}
		
		public void setZ(int z){
		if (z>=0){
		
			this.z=z;

		System.out.println("Valid");
	}
	}
		
		public void testTriangle(){
        if (x==y && y==z && x==z){
				System.out.println("equilateral");
					
		}
		
	        else if(x!=y && y!=z && x!=z){
		System.out.println("scalene");
				}

                else {
					System.out.println("isosceles");	
					}

		}
		public int getX(){
		return x;
		}
		
		public int getY(){
		return y;
		}
				
		public int getZ(){
		return z;
		}
		
		public void showinfo(){
			System.out.println(x);
			System.out.println(y);
			System.out.println(z);
			
	}
}