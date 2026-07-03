abstract class Vehicle{
	String model;
	Vehicle(String model){
		this.model=model;
	}
	abstract double calculateFuelCost(double distance);
	
	void displayModel(){
		System.out.println("Vehicle model"+model);
}
}
class Car extends Vehicle{
	Car(String model){
		super(model);
	}
	@Override
	double calculateFuelCost(double distance){
		return(distance/15*350);
	}
}

class Bike extends Vehicle{
	Bike(String model){
		super(model);
	}
	@Override
	double calculateFuelCost(double distance){
		return(distance/40*350);
	}
}
public class VehicleTest{
 public static void main(String[]args){
	double distance=100;
	Vehicle mycar=new Car("Toyota Corolla");
	Vehicle mybike=new Bike("Yamaha FZ");
	
	mycar.displayModel();
	double carCost=mycar.calculateFuelCost(distance);
	System.out.println("car fuel cost :"+carCost);
	System.out.println("....................................");
	
	mybike.displayModel();
	double bikeCost=mybike.calculateFuelCost(distance);
	System.out.println("bike fuel cost :"+bikeCost);
	System.out.println("....................................");
	
	double totalCost=carCost+bikeCost;
	System.out.println("ful Cost :"+totalCost);
 }
}
