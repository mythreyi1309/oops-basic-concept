package warehouse_managemant;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Orders o=new Orders();
		o.warehouse.addProduct(101, "Laptop", 70000.0, 8);
		o.warehouse.addProduct(102, "Foundation", 7000.0, 6);
		o.warehouse.addProduct(103, "Lipstick", 1000.0, 2);
		o.warehouse.addProduct(104, "HeadPhone", 3500.0, 10);
		o.warehouse.addProduct(105, "Sock", 150.0, 8);
		
		o.warehouse.displayProduct();
		Scanner scan=new Scanner(System.in);
		System.out.println("How products you want to order:");
		int orders=scan.nextInt();
		for(int i=1;i<=orders;i++) {
		System.out.println("Enter the product id : ");
		int id=scan.nextInt();
		System.out.println("Enter the quantity u need : ");
		int quantity=scan.nextInt();
		o.order(id, quantity);
		}
		scan.close();
	}

}
