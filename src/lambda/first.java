package lambda;

public class first {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//annonomus class
		
		I_demo demo=new I_demo() {
			
			public void show() {
				
				System.out.println("method override...");
			}
		};
		demo.show();

	}

}
interface I_demo{
	
	public void show();
	
}