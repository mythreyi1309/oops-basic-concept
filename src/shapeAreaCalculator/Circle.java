package shapeAreaCalculator;

public class Circle extends Shape {
	private int radius;
	
	Circle(int radius){
		this.radius=radius;
	}

	@Override
	double getArea() {
		
		return 3.14*radius*radius;
	}

	@Override
	void printShapeType() {
		System.out.println("Shape is Circle");
		
	}	

}
