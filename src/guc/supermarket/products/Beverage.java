package guc.supermarket.products;

public class Beverage extends GroceryProduct{
	sugarLevel sugarLevel;
	
	public Beverage(String name,double price,double discount,sugarLevel sugarlevel ) {
		super (name,price,discount);
		this.sugarLevel=sugarlevel;
		
	}

	public double getActualPrice() {
		return super.getActualPrice();
		
	}
	public String toString()
	{
		return super.toString() + "\n" + " sugarlevel " + sugarLevel;
	} 
	
	

	
}
