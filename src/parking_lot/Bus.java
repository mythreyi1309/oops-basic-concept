package parking_lot;

public class Bus extends Vehicle{

	public Bus(String owner,int vehicleNumber) {
		super(owner,vehicleNumber);
	}

	@Override
	int getCharge() {
		// TODO Auto-generated method stub
		return 80;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Bus";
	}

}
