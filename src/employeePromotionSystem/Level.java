package employeePromotionSystem;

public enum Level {
	
	JUNIOR(30000),MID(45000),SENIOR(60000),LEAD(80000);
	private int salary;

	Level(int salary) {
		this.salary=salary;
	}
	
	public int getSalary() {
		return salary;
	}
	
	public Level nextLevel() {
		switch(this) {
		
		case JUNIOR: return MID;
		case MID: return SENIOR;
		case SENIOR:return LEAD;
		default: return null;
		
		}
	}
	

}
