import java.util.Scanner;
class ArithmeticOperation{
	public static double performOperation(double num1,double num2,char operator){
		double result=0.0;
		switch(operator){
			case'+':result=num1+num2;
			break;
			case'-':result=num1-num2;
			break;
			case'*':result=num1*num2;
			break;
			case'/':result=num1/num2;
			if (num2==0.0){
				System.out.println("Cannot devide zero! ");
				 
			}
			break;
			default:System.out.println("You Entered Worng Index ");
			 System.exit(0);
		}
		return result;
	}
	public static void main(String[]args){
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter the num1");
		double num1= scanner.nextDouble();
		System.out.print("Enter the num2");
		double num2= scanner.nextDouble();
		System.out.print("Enter the operater");
		char operator= scanner.next().charAt(0);
		
		 String operationName = "";
        if (operator == '+') operationName = "Addition";
        else if (operator == '-') operationName = "Subtraction";
        else if (operator == '*') operationName = "Multiplication";
        else if (operator == '/') operationName = "Division";
        double result = performOperation(num1, num2, operator);
        System.out.println(operationName + " of the Numbers: " + num1 + operator + num2 + "=" +result);

        scanner.close();
	}
}