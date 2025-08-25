package studentGradingSystem;

public class Student {
	private String studentName;
	private int usn;
	private Subject[] subjects;

	public Student(int usn,String studentName,Subject[] subjects) {
		this.usn=usn;
		this.studentName=studentName;
		this.subjects=subjects;
		
	}

	public String getStudentName() {
		return studentName;
	}
	
	public int getUsn() {
		return usn;
	}

	public Subject[] getSubjects() {
		return subjects;
	}

	
	public int totalMarks(Subject[] s) {
		int total=0;
		for(int i=0;i<s.length;i++) {
			total=total+s[i].getMarks();
		}
		return total;
	}
	
	public double averageMarks(Subject[] s) {
		return totalMarks(s)/s.length;
	}
	
	public String getGade(Subject[] s) {
		double avg=averageMarks(s);
		if(avg>=85.0) {
			return "A";
		}
		else if(avg>=70.0 && avg<85.0) {
			return "B";
		}else if(avg>=60.0 && avg<70) {
			return "C";
		}else if(avg>=45 && avg<60) {
			return "D";
		}else {
			return "Fail";
		}
		
	}

}
