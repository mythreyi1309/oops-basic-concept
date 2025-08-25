package shapeAreaCalculator;

public class Main {

	public static void main(String[] args) {
		Shape c=new Circle(5);
		Shape r=new Rectangle(8.0,4.0);
		Shape t=new Triangle(4.5,6.0);
		c.printShapeType();
		System.out.println("And area is "+c.getArea());
		r.printShapeType();
		System.out.println("And area is "+r.getArea());
		t.printShapeType();
		System.out.println("And area is "+t.getArea());
		}
}
