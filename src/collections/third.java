package collections;

import java.util.TreeMap;

public class third {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeMap<Teacher,String>tree=new TreeMap<Teacher,String>();
		
		tree.put(new Teacher("abc=",280000), "solapur");
		tree.put(new Teacher("xyz=",20000), "solapur");
		tree.put(new Teacher("pqr=",210000), "solapur");
		tree.put(new Teacher("sola=",240000), "solapur");
		tree.put(new Teacher("aab=",22000), "solapur");
		
		System.out.println(tree);

	}

}
class Teacher implements Comparable<Teacher>{
	
	String name;
	int salary;
	
	Teacher(String name,int salary){
		
		this.name=name;
		this.salary=salary;
	}
	
	public int compareTo(Teacher t) {
		
		//return this.name.compareTo(t.name);
		return Integer.compare(this.salary, t.salary);
	}
	
	public String toString() {
		
		return name+""+salary;
	}
	
}
