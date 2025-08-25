package warehouse_managemant;

public class Product {
	
	private int id;
	private String productName;
	private double price;
	private int quantity;

	public Product(int id,String productName, double price,int quantity) {
		this.id=id;
		this.productName=productName;
		this.price=price;
		this.quantity=quantity;
	}

	public int getId() {
		return id;
	}
	
	public String getProductName() {
		return productName;
	}

	public double getPrice() {
		return price;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public void setQuantity(int quantity) {
		this.quantity=quantity;
	}
 
	@Override
	public String toString() {
		
		return this.id+"   "+this.productName+"   "+this.price+"   "+this.quantity;
	}

}
