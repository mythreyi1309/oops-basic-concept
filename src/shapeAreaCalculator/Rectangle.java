package shapeAreaCalculator;

public class Rectangle extends Shape {

	private double length;
	private double breadth;
	
	public Rectangle(double length,double breadth) {
		this.length=length;
		this.breadth=breadth;
	}
	
	@Override
	double getArea() {
		
		return length*breadth ;
	}

	@Override
	void printShapeType() {
		System.out.println("Shape is Rectangle");
		
	}

	

}
