package methodreference;

import java.lang.reflect.Field;

public class ten {

	public static void main(String[] args) throws ClassNotFoundException{
		// TODO Auto-generated method stub
		
		Class<?> cls=Class.forName("methodreference.demo12");
		 Field[] fields=cls.getDeclaredFields();
		 
		 System.out.println(fields.length);
		 
		 for(int i=0;i<fields.length;i++) {
			 System.out.println(fields[i]);
		 }

	}

}
class demo12{
	
	int age;
	public String name;
	private String emails;
}
