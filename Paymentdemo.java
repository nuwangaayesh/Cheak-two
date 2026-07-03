interface Payment {
	void pay(double amout);
	void generateReceipt();
}
class CreditCardPayment implements Payment{
	public void pay(double amout){
		System.out.println("Paid RS."+amout+"	using Credit Card");
}
	public void generateReceipt(){
		System.out.println("Recipt generated");
	}
}
class CashPayment implements Payment{
	public void pay(double amout){
		System.out.println("Paid RS."+amout+"	using Cash");
}
	public void generateReceipt(){
		System.out.println("Recipt generated");
	}
}
public class Paymentdemo{
	public static void main (String [] args){
		Payment cc=new CreditCardPayment();
		cc.pay(5000.0);
		cc.generateReceipt();
		
		Payment cash=new CashPayment();
		cash.pay(2000.0);
		cash.generateReceipt();
	}
}