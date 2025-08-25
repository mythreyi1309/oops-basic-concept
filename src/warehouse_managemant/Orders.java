package warehouse_managemant;

public class Orders {
	
	int id;
	int quantity;

	WareHouse warehouse=new WareHouse();
	//public Orders(String productName,int quantity) {
		//this.productName=productName;
		//this.quantity=quantity;
		
	//}
	
	public void order(int id,int quantity) {
		Product p=warehouse.findById(id);
		if(p!=null && quantity<=p.getQuantity())  {
			warehouse.updateStock(id, quantity);
			System.out.println("Your order is confirmed !!");
			
		}else if(quantity>p.getQuantity() && p!=null) {
			System.out.println("Insufficient quantity !! ");
		}else {
			System.out.println("No product found by that id");
		}
		
	}


}
