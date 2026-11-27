package methodreference;

import java.lang.reflect.Constructor;

public class first12 {

	public static void main(String[] args) throws ClassNotFoundException{
		// TODO Auto-generated method stub
		
		Class<?>cls=Class.forName("methodreference.fix");
		
		Constructor<?>[]con=cls.getDeclaredConstructors();
		for(int i=0;i<con.length;i++) {
			
			System.out.println(con[i]);
		}
		
		System.out.println(con.length);

	}

}

class fix{
	
	public fix() {
		System.out.println("****");
	}
	public fix(String s) {
		
		System.out.println(s);
	}
	private fix(int i,int j) {
		
	}
}
