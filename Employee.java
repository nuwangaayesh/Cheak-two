public class Employee{
	String name;
	String jobtitle;
	double salary;
	Employee(String name,String jobtitle,double salary){
		this.name=name;
		this.jobtitle=jobtitle;
		this.salary=salary;
	}
	public void displayDetails(){
		System.out.println("Employee Name :"+this.name);
		System.out.println("Job title :"+this.jobtitle);
		System.out.println("Salary : "+this.salary);
	}
	public double calculateAllowance(){
		if (this.salary>=45000){
			return 5000;
		}
		else {
			return 3000;
		}
	}
	public double calculateTax(){
		if (this.salary>=5000){
			return this.salary/100*8;
		}
		else {
			return this.salary/100*8;
		}
	}
	public double calculateNetSalary(){
		return this.salary+calculateAllowance()-calculateTax();
	}
	public static void main (String[]args){
		Employee e1=new Employee("John","Manager",50000);
		Employee e2=new Employee("Mary","Developer",45000);
		Employee e3=new Employee("David","Analyst",40000);
		
		
	e1.displayDetails();
	System.out.println("Allowance :"+e1.calculateAllowance());
	System.out.println("Tax :"+e1.calculateTax());
	System.out.println("Net Salary :"+e1.calculateNetSalary());
	System.out.println(".............................." );
	 
	 e2.displayDetails();
	System.out.println("Allowance :"+e2.calculateAllowance());
	System.out.println("Tax :"+e2.calculateTax());
	System.out.println("Net Salary :"+e2.calculateNetSalary());
	System.out.println(".............................." );
	
	e3.displayDetails();
	System.out.println("Allowance :"+e3.calculateAllowance());
	System.out.println("Tax :"+e3.calculateTax());
	System.out.println("Net Salary :"+e3.calculateNetSalary());
	System.out.println(".............................." );
	}
	 
}