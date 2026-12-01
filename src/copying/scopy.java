package copying;

public class scopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		
		student sc=new student("chikita");
		
		student sc1=(student)sc.clone();
		
		sc1.name="sona";
		
		System.out.println(sc.name);
		System.out.println(sc1.name);
		
		

	}

}

class student  implements Cloneable {
	
	String name;
	
	public student(String name) {
		
		this.name=name;
	}
	
	public Object clone()  throws CloneNotSupportedException{
		
		return super.clone();
		
		
		
		
	}
}
