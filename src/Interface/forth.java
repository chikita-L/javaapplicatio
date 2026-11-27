package Interface;

public class forth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		cal c=(i,j)->{System.out.println(i+j);};
		c.run(40, 40);
		
		

	}

}   //functional interface using lambda expresion
interface cal{
	
	void run(int i,int j);
}
