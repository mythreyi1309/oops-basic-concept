package studentGradingSystem;

public class Main {

	public static void main(String[] args) {
		Subject[] subs=new Subject[3];
		subs[0]=new Subject("Maths",80);
		subs[1]=new Subject("English",90);
		subs[2]=new Subject("Science",79);
		
		Student student=new Student(1001,"Alice",subs);
		System.out.println("Report of "+student.getStudentName());
		System.out.println("-------------------------------------------");
		System.out.println("Total Marks : "+student.totalMarks(subs));
		System.out.println();
		System.out.println("Average Marks : "+student.averageMarks(subs));
		System.out.println();
		System.out.println("Total Marks : "+student.getGade(subs));
		
	}

}
