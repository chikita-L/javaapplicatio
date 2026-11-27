package methodreference;
import java.util.function.Consumer;

public class insecond {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//instance method reference
		
		Demo1 d=new Demo1();
		
		Consumer<String>c=d::show;
		c.accept("hello");

	}

}
class Demo1{
	
	public void show(String s) {
		
		System.out.println(s);
	}
}