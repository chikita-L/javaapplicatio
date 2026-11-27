package Interface;

public class second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Teacher t=new Teacher();
		t.show();
		t.display();
		
		

	}

}   //normal interface is set of rules and implements the child class
interface School{
	
	void show();
	void display();
}

class Teacher implements School{
	
	public void show() {
		
		System.out.println("print the show method..");
	}
	
	public void display() {
		
		System.out.println("print the display method..");
	}
}
