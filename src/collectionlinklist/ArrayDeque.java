package collectionlinklist;

public class ArrayDeque {
	public static void main(String [] args) {
		//TODO Auto-generated method stub
		ArrayDeque <String> ob = new ArrayDeque<String>();
	

	
	ob . add ("Athul");
	ob . add ("25");
	ob . add ("Akhil");
	ob . add ("29");
	System.out.println(ob);
	
	ob.poll ();
	System.out.println(ob);
	
	ob . addFirst ("Ammu");
	ob . addLast ("Appu");

}
