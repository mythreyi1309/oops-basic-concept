package parking_lot;

import java.util.Scanner;

public class ImplementationVehicle {

	static Scanner scan=new Scanner(System.in);
	public static void main(String[] args) {
		//System.out.println("Enter the number of slots available for parking : ");
		int n=4;
		ParkingLot pl=new ParkingLot();
		for(int i=0;i<4;i++) {
			System.out.println("Enter the type of vehicle you want to park :");
			String vehi=scan.next();
			if(vehi.equalsIgnoreCase("car")) {
				System.out.println("Enter the vehicle number : ");
				int vnum=scan.nextInt();
				System.out.println("Enter the vehicle owner : ");
				String owner=scan.next();
				Vehicle v=new Car(owner,vnum);
				pl.addVehicle(v);
			}else if(vehi.equalsIgnoreCase("bike")) {
				System.out.println("Enter the vehicle number : ");
				int vnum=scan.nextInt();
				System.out.println("Enter the vehicle owner : ");
				String owner=scan.next();
				Vehicle v=new Bike(owner,vnum);
				pl.addVehicle(v);
			}else if(vehi.equalsIgnoreCase("bus")) {
				System.out.println("Enter the vehicle number : ");
				int vnum=scan.nextInt();
				System.out.println("Enter the vehicle owner : ");
				String owner=scan.next();
				Vehicle v=new Bus(owner,vnum);
				pl.addVehicle(v);
			}
		}
		
		pl.displayRevenue();
		
		
	}

}
