package parking_lot;

public class Bike extends Vehicle {

	public Bike(String owner, int vehicleNo) {
		super(owner,vehicleNo);
	}

	@Override
	int getCharge() {
		// TODO Auto-generated method stub
		return 35;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Bike";
	}

}
