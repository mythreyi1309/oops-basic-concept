package parking_lot;

public class Car extends Vehicle {
	
	Car(String owner, int vehicleNo){
		super(owner,vehicleNo);
	}

	@Override
	int getCharge() {
		
		return 50;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "car";
	}

	

}
