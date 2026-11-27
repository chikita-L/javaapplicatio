package methodreference;

import java.lang.reflect.Method;



public class nine {

	public static void main(String[] args) throws ClassNotFoundException{
		// TODO Auto-generated method stub
		
		
		Class<?>cls=Class.forName("methodreference.Student123");
		
		Method [] method=cls.getDeclaredMethods();
		
		
		for(int i=0;i<method.length;i++){
            System.out.println(method[i]);
            
            
		

	}

}
class Student123{
	
	public void show() {
		
		System.out.println("**********");
		}
	
	public void display(String s) {
		
		System.out.println(s);
	}
	
	private int demo(int i,int j) {
		return i+j;
	}
}}
