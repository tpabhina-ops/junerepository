package oppscls;

public class parent2 {
	void printparentmethod() {
		System.out.println("This is parent class");
	}
}
//child class inheriting from parent
class child extends parent2{
	void printchildmethod() {
		System.out.println("This is child class");
	
	}
}
 class main {
public main(String[] args) {
	// 1. calling parent method with parent object
	parent2 parentobj = new parent2();
	parentobj.printparentmethod();
	
	//2. calling child method with child object
	child childobj = new child();
	childobj.printchildmethod();
	
	//3. calling parent method with child object
	childobj.printparentmethod();
	
	
	}

}
