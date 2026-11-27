package basicjava;

public class six {

	public static void main(String[] args) {
		
		//swap two numbers
		
		int a=10,b=20;
		
		System.out.println("before swaping...");
		System.out.println("a="+a);
		System.out.println("b="+b);
		  //using third variable
//		int temp=a;  //temp=10 10=20 20=temp 
//		a=b;
//		b=temp;
		  
		
		//without third variable
		a=a+b;
		b=a-b;
		a=a-b;
		
		//multiplication
		
//		a=a*b;
//		b=a/b;
//		a=a/b;
		System.out.println("after swaping...");
		System.out.println("a="+a);
		System.out.println("b="+b);

	}

}
