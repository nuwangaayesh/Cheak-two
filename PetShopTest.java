interface TaxCalculatable{
	double calculateTax(double price);
}
abstract class PetFood implements TaxCalculatable{
	private String foodname;
	private double baseprice;
	PetFood(String foodname,double baseprice){
		this.foodname=foodname;
		this.baseprice=baseprice;
	}
	public String getfoodname(){
		return foodname;
	}
	public double getbaseprice(){
		return baseprice;
	}
	public void setfoodname(String x){
		foodname=x;
	}
	public void setbaseprice(double y){
		baseprice=y;
	}
	abstract void displayFoodDetails();
	public double calculateTax(double price){
		return price*0.10;
	}
}
class DogFood extends PetFood{
	DogFood(String foodname,double baseprice){
		super(foodname,baseprice);
	}
	@Override
	void displayFoodDetails(){
		System.out.println("Food name :"+getfoodname());
		System.out.println("Base price :"+getbaseprice());
		double tax=calculateTax(getbaseprice());
		System.out.println("Tax (10%) :RS."+tax);
	}
}


class CatFood extends PetFood{
	CatFood(String foodname,double baseprice){
		super(foodname,baseprice);
	}
	@Override
	void displayFoodDetails(){
		System.out.println("Food name :"+getfoodname());
		System.out.println("Base price :"+getbaseprice());
		double tax=calculateTax(getbaseprice());
		System.out.println("Tax (10%) :RS."+tax);
	}
}
public class PetShopTest{
	public static void main(String[]args){
		PetFood dogFood =new DogFood("chicken",1500);
		PetFood catFood =new CatFood("fish",1000);
		
		dogFood.displayFoodDetails();
		 
		
		catFood.displayFoodDetails();
		 
		
		double dogtotal=dogFood.getbaseprice()+dogFood.calculateTax(dogFood.getbaseprice());
		double cattotal=catFood.getbaseprice()+catFood.calculateTax(catFood.getbaseprice());
		double totalbill=dogtotal+cattotal;
		System.out.println("total bill :"+totalbill);
	}
}