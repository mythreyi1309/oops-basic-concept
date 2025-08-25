package employeePromotionSystem;

public class EmployeePromotionSystem {

	static private int count=0;
	Employee[] employees=new Employee[4];
	
	public void addEmployee(int id,String name,Level designation) {
		if(count<employees.length) {
			employees[count]=new Employee(id, name, designation);
			count++;
			System.out.println("Added Successfully");
			
		}else {
			System.out.println("System is full!!");
		}
	}
	
	public void promoteEmployee(int id) {
		
		for(int i=0;i<count;i++) {
			if(employees[i].getId()==id) {
				employees[i].promote();
				return;
			}
			
		}
		
			System.out.println("Invalid id");
		
		
	}

}
