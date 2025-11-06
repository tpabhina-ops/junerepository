package oppscls;

public class main4 {


//main.java

	public static void main(String[] args) {
		//create an object of the person class
		Person4 person1 = new Person4();
		//Set values using setter methods
		person1.setName("Anju");
		person1.setAge(32);
		person1.setCountry("USA");
		//Get and print values using getter methods
		System.out.println("Name: " + person1.getName());
		System.out.println("Age: " + person1.getAge());
		System.out.println("Country: " + person1.getCountry());
	}
}
