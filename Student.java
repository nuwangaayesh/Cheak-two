public class Student{
	private String regnumber;
	private String name;
	private char sex;
	private int yearOfstudy;
	private int age;
	
	public Student (String regnumber, String name, char sex, int yearOfstudy, int age){
		this.regnumber=regnumber;
		this.name=name;
		this.sex=sex;
		this.yearOfstudy=yearOfstudy;
		this.age=age;
	}
	
	
	public void setYearOfstudy(int yearfstudy){
		this.yearOfstudy=yearOfstudy;
	}
	public void setAge(int age){
		this.age=age;
	}
	
	
	public String getRegnumber(){
		return regnumber;
	}
	public String getName(){
		return name;
	}
	public char getSex(){
		return sex;
	}
	public int getYearOfstudy(){
		return yearOfstudy;
	}
	public int getAge(){
		return age;
	}
	
	
	public void displayDetails(){
		System.out.println(regnumber+"	"+name+"	"+sex+"	"+yearOfstudy+"	"+age);
	}
}