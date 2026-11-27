package collections;

import java.util.TreeMap;

public class first {
	
	public static void main(String[]args) {
		
		TreeMap<Employee,String>tre=new TreeMap<Employee,String>();
		
		tre.put(new Employee("abc",1), "pune");
		tre.put(new Employee("xyz",2), "mumbai");
		tre.put(new Employee("pqr",3), "solapur");
		
		System.out.println(tre);
		
		
	}

}
class Employee implements Comparable<Employee>{
	
	String name;
	int id;
	
	Employee(String name,int id){
		
		this.name=name;
		this.id=id;
	}
	
	public int  compareTo(Employee e) {
		
		return this.name.compareTo(e.name);
		
		//return Integer.compare(this.id,e.id);
	}
	
	public String toString() {
		
		return name +""+id;
	}
	
}
