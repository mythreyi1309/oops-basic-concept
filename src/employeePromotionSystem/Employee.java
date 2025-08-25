package employeePromotionSystem;

public class Employee {
	
	private int id;
	private String name;
	private Level designation;
	private int salary;

	public Employee(int id,String name,Level designation) {
		this.id=id;
		this.name=name;
		this.designation=designation;
		this.salary=designation.getSalary();
		
	}
	
	public void promote() {
		Level l=designation.nextLevel();
		if(l!=null) {
			System.out.println("Employee "+this.name+" has been promoted to "+this.designation.nextLevel());
		}else {
			System.out.println("Employee "+this.name+" is already in the high level !!");
		}
	}
	@Override
	public String toString() {
		
		return this.id+" "+this.name+" "+this.designation+" "+this.salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}


	public Level getDesignation() {
		return designation;
	}



	public int getSalary() {
		return salary;
	}

	

}
