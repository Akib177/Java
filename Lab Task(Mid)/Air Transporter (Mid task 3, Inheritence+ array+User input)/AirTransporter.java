public class AirTransporter{
	private String manufacturer;
	private double maxAltitude;
	private double maxSpeed;

	public  AirTransporter (){


	}
	public  AirTransporter(String manufacturer, double maxAltitude,double maxSpeed){

		setManufacturer(manufacturer);
        setMaxAltitude(maxAltitude);
		setMaxSpeed(maxSpeed);
	}
	public void setManufacturer(String manufacturer){
		this.manufacturer=manufacturer;
	}
	public String getManufacturer(){
		return manufacturer;
	}
	public void setMaxAltitude(double maxAltitude){
		this.maxAltitude=maxAltitude;
	}
	public double getMaxAltitude(){
		return maxAltitude;
	}
	public void setMaxSpeed(double maxSpeed){
		this.maxSpeed=maxSpeed;
	}
	public double getMaxSpeed(){
		return maxSpeed;
	}
	public void showDetails(){

		System.out.println();
		System.out.println("Air Transporter Details");
		System.out.println();
		System.out.println("Manufacturer: "+ manufacturer);
		System.out.println("Max Altitude: "+ maxAltitude + " ft");
		System.out.println("Max Speed: "+ maxSpeed + " KM/Hr" );

	}
}