package studentGradingSystem;

public class Subject {
	
	private String subName;
	private int marks;

	public Subject(String subName, int marks) {
		this.subName=subName;
		this.marks=marks;
		
	}

	public String getSubName() {
		return subName;
	}

	public int getMarks() {
		return marks;
	}

}
