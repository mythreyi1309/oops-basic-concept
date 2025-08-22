package parking_lot;

public abstract class Vehicle {


	private String owner;
	private int vehicleNo;
	
	Vehicle(String owner, int vehicleNo){
		this.owner=owner;
		this.vehicleNo=vehicleNo;
	}
	
	abstract int getCharge();

	public String getOwner() {
		return owner;
	}

	public int getVehicleNo() {
		return vehicleNo;
	}
}
