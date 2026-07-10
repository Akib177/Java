public class CargoAirliner extends  AirTransporter {
    private int maxCargoWeight;

    public CargoAirliner() {
		
        
    }

    public CargoAirliner(String manufacturer, double maxAltitude, double maxSpeed, int maxCargoWeight) {
       super (manufacturer, maxAltitude, maxSpeed);
       
        setmaxCargoWeight (maxCargoWeight);
    }

    public void setmaxCargoWeight(int weight) {
        this.maxCargoWeight = weight;
    }

    public int getmaxCargoWeight() {
        return maxCargoWeight;
    }

    public void showDetails() {
		
		super.showDetails();
        System.out.println("Max Weight Capacity: " + maxCargoWeight+ " KG");
		System.out.println();

    }
}
