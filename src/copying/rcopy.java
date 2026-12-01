package copying;

public class rcopy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		shared s=new shared(100,"chikita");
		
		System.out.println(s.name);
		
		shared s1=s;
		
		s1.name="sona";
		
		System.out.println(s.name);
		System.out.println(s1.name);
		
		
	
		

	}

}

class shared{
	
	int id;
	String name;
	
	public shared(int id,String name) {
		
		this.id=id;
		this.name=name;
	}
}
