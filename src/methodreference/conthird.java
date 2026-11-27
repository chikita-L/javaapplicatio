package methodreference;

import java.util.function.Supplier;

public class conthird {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Supplier<student>s=student::new;
		s.get();

	}

}
class student{
	
	student(){
		
		System.out.println("this is constructor");
	}
}