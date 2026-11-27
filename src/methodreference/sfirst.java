package methodreference;
import java.util.function.Consumer;

public class sfirst {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Consumer<String>c=demo::show;
		c.accept("i am software developer");
		
		

	}

}
class demo{
	
	public static void show(String s) {
		
		System.out.println(s);
	}
}
