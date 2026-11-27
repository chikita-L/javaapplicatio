package methodreference;

import java.lang.reflect.Field;

public class fffirst {

	public static void main(String[] args) throws ClassNotFoundException{
		// TODO Auto-generated method stub
		
		Class<?>cls=Class.forName("methodreference.lg");
		
		Field[]fields=cls.getDeclaredFields();
		
		for(int i=0;i<fields.length;i++) {
			System.out.println(fields[i]);
		}
		System.out.println(fields.length);

	}

}
class lg{
	
	int age;
	public String name;
	private String emails;
}
