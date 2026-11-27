package collections;
import java.util.Comparator;

import java.util.TreeMap;

public class fifth {
	
	//Comparable: Teacher class स्वतः सांगते की sorting कशी करायची.
   //Comparator: दुसरी class सांगते की Teacher ची sorting कशी करायची.

	public static void main(String[] args) {
		
		
		//
		// TODO Auto-generated method stub
		
		TreeMap<School,String>tree=new TreeMap<School,String>(new nameComparator());
		
		tree.put(new School("abc",20000), "p");
		tree.put(new School("xyz",22000), "y");
		tree.put(new School("pqr",28000), "u");
		tree.put(new School("lmn",29000), "l");
		tree.put(new School("ijk",25000), "k");
		
		System.out.println(tree);

	}

}
class School{
	
	String name;
	int salary;
	
	School(String name,int salary){
		
		this.name=name;
		this.salary=salary;
	}
	
	public String toString() {
		
		return name+""+salary;
	}
	
}

class nameComparator implements Comparator<School>{
	
	public int compare(School t,School t1) {
		
		return t.name.compareTo(t1.name);
	}
	
	
}
