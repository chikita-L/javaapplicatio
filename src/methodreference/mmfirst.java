package methodreference;

import java.lang.reflect.Method;

public class mmfirst {

	public static void main(String[] args) throws ClassNotFoundException {
		// TODO Auto-generated method stub
		
		Class<?>cls=Class.forName("methodreference.college");
		
		Method[]methods=cls.getDeclaredMethods();
		
		for(int i=0;i<methods.length;i++) {
			System.out.println(methods[i]);
		}
		System.out.println(methods.length);

	}

}

class college{
	
	public void demo() {
		System.out.println("*******");
	}
	
	public void display(int i) {
		System.out.println(i);
	}
	private int show(int i,int j) {
		
		return i+j;
	}
}
