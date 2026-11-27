package Interface;

public class first {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog d=new Dog();
		d.sound();

	}

}

interface Animal{
	
	void sound();
}

class Dog implements Animal{
	
	public void sound() {
		
		System.out.println("dogs bark....");
	}
}
