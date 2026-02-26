package guc.supermarket.products;

public class DairyProduct extends GroceryProduct {
	Fat fat;
	
	public DairyProduct(String name,double price,double discount, Fat fat) {
		super(name,price,discount);
		this.fat=fat;
	}

	public double getActualPrice() {
		return super.getActualPrice();
		
	}
	public String toString()
	{
		return super.toString()+ "\n" + " Fat Level" + fat;
	} 
	
	
}
