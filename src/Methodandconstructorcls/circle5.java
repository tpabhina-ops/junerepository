package Methodandconstructorcls;

public class circle5 {
	double radius;
	// constructor to initialize radius
	circle5(double r){
		radius = r;
	}
	//method to calculate area
	double area() {
		return Math.PI* radius*radius;
	}
	// method to display details
	void display() {
		System.out.println("Radius:" +radius);
		System.out.println("Area:" +area());
		System.out.println("------------------------");
	}
	public static void main(String[] args) {
		//create three circle objects
		circle5 c1 = new circle5(2.0);
		circle5 c2 = new circle5(12.0);
		circle5 c3= new circle5(24.0);
		//display radius and area for each circle
		c1.display();
		c2.display();
		c3.display();
		
		
		
	}

}
