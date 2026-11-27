package methodreference;

import java.lang.reflect.Constructor;

public class op {

	public static void main(String[] args)  throws ClassNotFoundException {
		// TODO Auto-generated method stub
		
		Class<?>cls=Class.forName("methodreference.work");
		
		Constructor<?>[]con=cls.getDeclaredConstructors();
		
		for(int i=0;i<con.length;i++) {
			
			System.out.println(con[i]);
		}
		System.out.println(con.length);

	}

}

class work{
	
	public work() {
		
	
	}
	
	public work(int i) {
		
		
	}
	
	private work(int i,int j) {
		
		
	}
	
	
}
