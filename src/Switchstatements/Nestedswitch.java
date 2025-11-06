package Switchstatements;

public class Nestedswitch {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		int qualification = 1;
		char course = 'c';
		switch(qualification) {
		case 1: System.out.println("UG");
		switch(course) {
			case 'a': System.out.println("Bsc");
			break;
			case'b' : System.out.println("BBA");
			break;
			case'c' : System.out.println("BCA");
			break;
			default : System.out.println("Wrong Input");
		   }
		break;
		case 2 : System.out.println("PG");
		switch(course) {
		case 'a' : System.out.println("Msc");
		break;
		case'b' : System.out.println("MBA");
		break;
		case 'c' : System.out.println ("MCA");
		break;
		default : System.out.println("Invalid input!");
		}
		default : System.out.println("Invalid choice");
		}
			
		}
		
	}


