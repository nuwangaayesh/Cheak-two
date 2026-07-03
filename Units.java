import java.util.Scanner;
class Units{
	public static void main(String[]args){
	Scanner x= new Scanner(System.in);
	System.out.println("Enter the number of units consumed: ");
	int y=x.nextInt();
	double total=0;
	if(y>150){
		total=(7.85*60)+(10*90)+(27.75*(y-150));
	}
	else if (y>60){
		total=(7.85*60)+(10.00*(y-60));
	}
	else{
		total=7.85*y;
	}
	
	System.out.println("Total Electricity Bill: Rs. "+total);
}
}