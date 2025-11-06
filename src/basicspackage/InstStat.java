package basicspackage;

public class InstStat {
	//instance variable
	//variable declaration
	String name;
	int age;
	String email;
	static String course="Testing";//static variabledcl with initialization
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InstStat st1 = new InstStat(); // object creation
		System.out.println("student Name ="+(st1.name="Abhina"));
		System.out.println("student Age ="+(st1.age=26));
		System.out.println("student Email ="+(st1.email= "tpabhina@gmail.com"));
		System.out.println("COURSE ="+course);
		InstStat st2 = new InstStat();
		System.out.println("student Name ="+(st2.name="Athul"));
		System.out.println("student Age ="+(st2.age=24));
		System.out.println("student Email ="+(st2.email= "tpathul@gmail.com"));
		System.out.println("COURSE ="+(course="MEARN"));// course changed to MEARN
		InstStat st3 = new InstStat();
		System.out.println("student Name ="+(st3.name="Anju"));
		System.out.println("student Age ="+(st3.age=25));
		System.out.println("student Email ="+(st3.email= "tpanju@gmail.com"));
		System.out.println("COURSE ="+(course="FULLSTACK"));// course changed to FULLSTACK
		
				
		
		
	}
}
