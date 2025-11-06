package oppscls;

abstract  class Animal7 {
	public abstract void sound();

}
 class Lion extends Animal7 {
	@Override
	public void sound() {
		
		System.out.println("Roar");
	}
}
 class Tiger extends Animal7{
	@Override
	public void sound() {
		System.out.println("Growl");
	}
}
 class Main7{
	public static void main(String[] args) {
		Animal7 lion = new  Lion ();
		Animal7 tiger = new Tiger();
		System.out.print("The lion makes the sound:");
		lion.sound();
		System.out.print("The tiger makes the sound:");
		tiger.sound();
	}
	
	
 }
