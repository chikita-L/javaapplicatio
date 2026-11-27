package lambda;

public class fifth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		version v=(int i,int j)->{return i+j;};
		System.out.println(v.demo(100, 100));

	}

}
interface version{
	
	int demo(int i,int j);
}
