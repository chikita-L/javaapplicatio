package copying;

public class first {

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		
		shared1 sc=new shared1("abc");
		
		System.out.println(sc.name);
		
		shared1 sc1=(shared1)sc.clone();
		
		sc1.name="xyz";
		
		System.out.println(sc1.name);
		
		

	}

}

class shared1 implements Cloneable{
	
	String name;
	
	public shared1(String name) {
		this.name=name;
	}
	
	public Object clone() throws CloneNotSupportedException {
		
		return super.clone();
		
	}
}
