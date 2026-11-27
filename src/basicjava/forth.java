package basicjava;

public class forth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i=5;   // 1*1=1 1*2=2 2*3=6 6*4=24 24*5=10 
		int fact=1;
		
		for(i=1;i<=5;i++) {
			
			 fact=fact*i;
		}
		System.out.println(fact);

	}

}
