package guc.supermarket.products;

public class GroceryProduct {
	String name;
	double price;
	double discount;
	
	
	public GroceryProduct() {
		
	}
	
	
	public GroceryProduct(String name,double price,double discount) {
	this.name=name;
	this.price=price;
	this.discount=discount;
	
	}

	public double getActualPrice() {
		double DiscountAmount = price * (discount/100);
		return price - DiscountAmount;
		
	}
	
	public String toString()
	{
		return "Name " + name + "\n" + "Price "+ price + "\n" + "Discount " + discount ;
	}
}
