package employeePromotionSystem;

public class Main {
	public static void main(String[] args) {
		EmployeePromotionSystem es=new EmployeePromotionSystem();
		es.addEmployee(11,"Ramu",Level.JUNIOR);
		es.addEmployee(12,"Leela",Level.SENIOR);
		es.addEmployee(3,"Mantu",Level.MID);
		es.addEmployee(4,"Kintu",Level.LEAD);
		 
		es.promoteEmployee(11);
		es.promoteEmployee(4);
		//es.promoteEmployee(10);
		es.promoteEmployee(2);
	}

}
