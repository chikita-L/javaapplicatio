package lambda;

import java.util.function.Predicate;

public class six {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//predicat interface method is test() and datatype boolean 
		
//		Predicate<Integer>pred=p->{return p%2==0;};
//		System.out.println(pred.test(18));
		
		Predicate<Integer>pred=p->{return p>10  && p<10;};
		System.out.println(pred.test(5));
		
		
		

	}

}
