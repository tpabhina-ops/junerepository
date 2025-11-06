package oppscls;

public class createbaseclass5 {
	// base class
	abstract class shape {
		public abstract double calculateArea();
	}
	//subclass for circle
	abstract class Circle extends shape {
		private double radius;
		public Circle(double radius) {
			this.radius = radius;
		}
		@Override
		public double calculateArea() {
			return Math.PI * radius * radius;
		}
	}
	//subclass for rectangle
	abstract class rectangle extends shape {
		private double length;
		private double width;
		private double radius;
		
		public rectangle(double length,double width) {
			this.length = length;
			this.width = width;
		}
		@Override
		public double calculateArea() {
			return Math.PI* radius * radius;
		}
	}
	//subclass for triangle
	abstract class triangle extends shape {
		private static final int width = 0;
		private static final int length = 0;
		private double base;
		private double higth;
		private double height;
		public triangle (double base ,double height) {
			this.base = base;
			this.higth = height;
		}
		@Override
		public double calculateArea() {
			return 0.5 * base * height;
			
		}
	}
	//main class to test the program
	public class main {
		public static void main (String[] args) {
			 shape circle = new Circle (5.0);
			 shape rectangle = new rectangle(4.0,6.0);
			 shape triangle = new triangle(3.0,8.0);
			 
			 System.out.println("Area of cricle: "  + circle.calculateArea());
			 System.out.println("Area of rectangle: "  + rectangle.calculateArea()); 
			 System.out.println("Area of triangle: "  + triangle.calculateArea()); 
	
			
			
		
			
		
			
		
	}

}
