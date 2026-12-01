package copying;

public class second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		demo d=new demo(100,"shashi");
		
		//System.out.println(d.name);
		
		demo d2=d;
		d2.name="cikita";
		System.out.println(d2.name);
	}

}
class demo{
	
	int id;
	String name;
	
	public demo(int id,String name) {
		
		this.id=id;
		this.name=name;
	}
}
