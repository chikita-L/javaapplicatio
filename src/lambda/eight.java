package lambda;
import java.util.function.Consumer;

public class eight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Consumer<String>con=(t)->{System.out.println(t.toUpperCase());};
		con.accept("java");
		
		 

	}

}
