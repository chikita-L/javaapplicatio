package methodreference;

import java.util.function.Predicate;

public class forth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Predicate<Integer>pred=pro::check;
		System.out.println(pred.test(20));
		System.out.println(pred.test(20));
	}

}

class pro{
	
	public static boolean check(int i) {
		
		return i>15;
	}
}
