class Artwork{
	private String title;
	private String artist;
	private int yearCreated;
	Artwork(String title,String artist,int yearCreated){
		this.title=title;
		this.artist=artist;
		this.yearCreated=yearCreated;
	}
	public void settitle(String x){
		title=x;
	}
	public void setartist(String y){
		artist=y;
	}
	public void setyearCreated(int z){
		yearCreated=z;
	}
	public String gettitle(){
		return title;
	}
	public String getartist(){
		return artist;
	}
	public int getyearCreated(){
		return yearCreated;
	}
	public void displayDetails(){
		System.out.println("---Artwork Details---");
		System.out.println("Title :"+title);
		System.out.println("Artist :"+artist);
		System.out.println("Year Created :"+yearCreated);
	}
}
class Painting extends Artwork{
	private String medium;
	private boolean isFramed;
	Painting(String title, String artist, int yearCreated, String medium) {
        super(title, artist, yearCreated);
        this.medium = medium;
    }
	Painting(String title,String artist,int yearCreated, String medium, boolean isFramed){
	super(title, artist, yearCreated);
	this.medium=medium;
	this.isFramed=isFramed;
	}
	public void setmedium(String a){
		medium=a;
	}
	public void setisFramed(boolean b){
		isFramed=b;
	}
	public String getmedium(){
		return medium;
	}
	public boolean getisFramed(){
		return isFramed;
	}
	public void displayDetails(){
		super.displayDetails();
		System.out.println("medium: "+medium);
		System.out.println("isFramed"+isFramed);
	}
}

class Sculpture extends Artwork{
	private String meterial;
	private double weight;
	Sculpture(String title,String artist,int yearCreated,String meterial){
		   super(title,artist,yearCreated);
		this.meterial=meterial;
	}
	Sculpture(String title,String artist,int yearCreated,String meterial,double weight){
		super(title, artist, yearCreated);
		this.meterial=meterial;
		this.weight=weight;
	}
	public void setmeterial(String p){
		meterial=p;
	}
	public void setweight(double q){
		weight=q;
	}
	public String getmeterial(){
		return meterial;
	}
	public double getweight(){
		return weight;
	}
	public void displayDetails(){
		super.displayDetails();
		System.out.println("material: "+meterial);
		System.out.println("weight: "+weight);
    }
}

public class ArtGallery{
	public static void main(String []args){
		Painting p1=new Painting("Sunrise Glory","Emma Clark",2021,"oil",true);
		Painting p2=new Painting("Abstract Vibes","Liam Smith",2020,"Acrylic",false);
		Painting p3=new Painting("Nature Reflections","Ava Johnson",2022,"Watercolor",true);
		
		Sculpture s1 = new Sculpture("Stone Majesty", "Ava Johnson", 2018, "Stone", 350.0);
        Sculpture s2 = new Sculpture("Wooden Wonder", "Noah Brown", 2019, "Wood", 120.0);
        Sculpture s3 = new Sculpture("Metal Titan", "Liam Smith", 2023, "Metal", 500.0);
        Sculpture s4 = new Sculpture("Marble Harmony", "Emma Clark", 2021, "Marble", 200.0);
		
		Painting[]paintings={p1,p2,p3};
		Sculpture[]sculptures={s1,s2,s3,s4};
		for (int i=0;i<paintings.length;i++){
			if (paintings[i].gettitle().equals("Sunrise Glory")){
				paintings[i].setartist("Emma C. Clark");
			}
		}
		System.out.println("After 2020 .......");
		for (int i=0;i<paintings.length;i++){
			if (sculptures[i].getyearCreated()>2020){
				sculptures[i].displayDetails();
			}
		}
		
		System.out.println(".............All data ........");
		for (int i=0;i<paintings.length;i++){
			if (paintings[i].getmeterial()==true){
			paintings[i].displayDetails();
            sculptures[i].displayDetails();			
			}
		}
	}
}
