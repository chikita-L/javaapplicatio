package collections;

import java.util.TreeMap;

public class second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		TreeMap<Student,String>tree=new TreeMap<Student,String>();
		tree.put(new Student("abc",20000),"solapur");
		tree.put(new Student("xyz",290000), "pune");
		tree.put(new Student("pqr",10000), "mumbai");
		
		System.out.println(tree);
	}

}

class Student implements Comparable<Student>{
	
	String name;
	int salary;
	
	Student(String name,int salary){
		
		this.name=name;
		this.salary=salary;
	}
	
	public int compareTo(Student e) {
		
		//return this.name.compareTo(e.name);  //compare string name
		
		return Integer.compare(this.salary, e.salary);  //compare int value salary
	}
	
	public String toString() {
		
		return name+""+salary;
	}
}
