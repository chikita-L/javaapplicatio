package collections;

import java.util.TreeMap;
import java.util.Comparator;

public class compa {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		
TreeMap<Student12,String>tree=new TreeMap<Student12,String>(new NameComparator());
		
		tree.put(new Student12("shashi",2000000), "p");
		tree.put(new Student12("chikita",40000), "q");
		tree.put(new Student12("amol",50000), "r");
		tree.put(new Student12("vishal",90000), "s");
		tree.put(new Student12("mahesh",70000), "t");
		tree.put(new Student12("lalita",250000), "l");
		
		System.out.println(tree);

	}

}
class Student12{
	
	String name;
	int salary;
	
	Student12(String name,int salary){
		
		this.name=name;
		this.salary=salary;
	}
	
	public String toString() {
		
		return name+""+salary;
	}
}

class NameComparator implements Comparator<Student12>{
	
	public int compare(Student12 s,Student12 s1) {
		
		return s.name.compareTo(s1.name);
	}
}
