package Interface;

public class third {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Mydemo d=new Mydemo() {
			
			public void show() {
				
				System.out.println("i am studing...");
			}
		};
		d.show();
		
		
		

	}

}
//functional interface  is having only one abstract method  is also annonumus class

interface Mydemo{
	
	void show();
}
