 class Cricle{
	 private String color;
	 private double radius;
	 
	 public Cricle(){
		 color="Red";
		 radius=1.0;
	 }
	 public Cricle(double radius){
		this.radius=radius;
		this.color="Red";
	 }
	 public Cricle(String color,double radius){
		 this.radius = radius;
		 this.color=color;
	 }
	 public double getRadius(){
		 return radius;
	 }
	public void setRadius(double radius){
		this.radius=radius;
	}
	public String getColor(){
		return color;
	}
	public void setColor(String color){
		this.color=color;
	}
	public double getArea(){
		return Math.PI*radius*radius;
	}
	public String toString(){
		return "Radius: "+radius+", Color: "+color;
	}
 }
 