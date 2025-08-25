package warehouse_managemant;

public class WareHouse {
	
	private Product[] products;
    private int count;
	public WareHouse() {
		this.products=new Product[4];
		this.count=0;
	}
	
	public int getCount() {
		return count;
	}

	public void addProduct(int id,String productName,double price, int quantity) {
		if(count==products.length){
			System.out.println("WAREHOUSE is full .... No space left to add "+productName );
		}
		else{
			Product p=new Product(id,productName,price,quantity);
			products[count]=p;
			count++;
		} 
	}
	
	public Product findById(int id) {
		for(int i=0;i<count;i++) {
			if(products[i].getId()==id) {
				return products[i];
				
			}
		}return null;
	}
	
	public void updateStock(int id,int quantity) {
		Product product=findById(id);
		if(product!=null) {
			int updatedquantity=product.getQuantity()-quantity;
			product.setQuantity(updatedquantity);
			System.out.println("Product details updated ");
		}else {
			System.out.println("No product is found with that id");
		}
	}

	public void displayProduct() {
		for(int i=0;i<count;i++) {
			System.out.println(products[i]);
		}
	}

}
