package lambda;

import java.util.function.Function;

public class seventh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//function interface method is apply
		
//		Function<Integer,Integer>fun=(t)->{return t*t;};
//		
//	     int result=(fun.apply(8));
//	     System.out.println(result+10);
//	     
		
	Function<String,Integer>fun=(p)->{return p.length();};
		System.out.println(fun.apply("chikita"));

	}

}
