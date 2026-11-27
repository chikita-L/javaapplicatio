package collections;

import java.util.TreeMap;

public class com {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeMap<Employee6,String>tree=new TreeMap<Employee6,String>();
		
		tree.put(new Employee6("shashi",2000000), "p");
		tree.put(new Employee6("chikita",40000), "q");
		tree.put(new Employee6("amol",50000), "r");
		tree.put(new Employee6("vishal",90000), "s");
		tree.put(new Employee6("mahesh",70000), "t");
		tree.put(new Employee6("lalita",250000), "l");
		
		System.out.println(tree);

	}

}

class Employee6 implements Comparable<Employee6>{
	
	String name;
	int salary;
	
	Employee6(String name,int salary){
		
		this.name=name;
		this.salary=salary;
	}
	
	public int compareTo(Employee6 e) {
		
		return this.name.compareTo(e.name);
		//return Integer.compare(this.salary, e.salary);
	}
	
	public String toString() {
		
		return name+""+salary;
	}
	
}
