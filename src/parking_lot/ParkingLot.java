package parking_lot;

public class ParkingLot {

	int totalRevenue;
	Vehicle[] slotNeeded;
	
	public ParkingLot() {
		
		this.slotNeeded=new Vehicle[4];
		this.totalRevenue = 0;
	}
	
	public void addVehicle(Vehicle v) {
		
		for(int i=0; i<slotNeeded.length;i++) {
			if(slotNeeded[i]==null) {
				slotNeeded[i]=v;
				if (v instanceof Car) {
					Car car= (Car) v;
					System.out.println(car+" ----> "+v.getOwner()+"  "+v.getCharge());
					totalRevenue+=v.getCharge();
					return;
				}
				if (v instanceof Bike) {
					Bike bike= (Bike) v;
					System.out.println(bike+" ----> "+v.getOwner()+"  "+v.getCharge());
					totalRevenue+=v.getCharge();
					return;
				}
				if (v instanceof Bus) {
					Bus bus= (Bus) v;
					System.out.println(bus+" ----> "+v.getOwner()+"  "+v.getCharge());
					totalRevenue+=v.getCharge();
					return;
				}
				
			}
			
			
		}
		System.out.println("No Space to park");
	}
	
	public void displayRevenue() {
		
		System.out.println(totalRevenue);
		
	}

}
