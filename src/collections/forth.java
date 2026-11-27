package collections;

import java.util.TreeMap;

public class forth {

	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub
		TreeMap<Demo,String>tree=new TreeMap<Demo,String>();
		tree.put(new Demo("abc",1), "solapur");
		tree.put(new Demo("xzy",2), "sola");
		tree.put(new Demo("abb",4), "pune");
		tree.put(new Demo("aaa",5), "mumbai");
		tree.put(new Demo("aab",6), "solapu");
		System.out.println(tree);
	}

}
class Demo implements Comparable<Demo>{
	
	String name;
	int id;
	
	Demo(String name,int id){
		
		this.name=name;
		this.id=id;
	}
	public int compareTo(Demo d) {
		
		return this.name.compareTo(d.name);
	}
	
	public String toString() {
		
		return name+""+id;
	}
	
}