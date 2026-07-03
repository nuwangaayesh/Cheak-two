import java.util.Scanner;
public class BMI{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your weight (pounds):");
		double x =  sc.nextDouble();
		System.out.print("Enter Your height(inchees) :");
		double y = sc.nextDouble();
		double weight =x*0.48359237;
		double height=y*0.0264;
		
		double bmi=(weight/(height*height));
		if (bmi>=30){
			System.out.println("Your BMI is Obesity");
		}
		else if (bmi>=25){
			System.out.println("Your BMI is Overweight");
		}
		else if (bmi>=18.5){
			System.out.println("Your BMI is Normal");
		}
		else{
			System.out.println("Your BMI is Underweight");
		}
		
	}
}