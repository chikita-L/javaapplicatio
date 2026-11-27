package multithreading;

public class second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int age=17;
		
		
		try {
		if(age<18) {
			
			throw new RuntimeException(" dhappa");
		}
		}catch(RuntimeException ex) {
			
			ex.printStackTrace();
			
		}
		System.out.println("THE END!");

	}

}
