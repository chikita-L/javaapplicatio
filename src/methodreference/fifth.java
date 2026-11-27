package methodreference;

import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

public class fifth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>list=new ArrayList<Integer>();
		
		list.add(20);
		list.add(25);
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(23);
		list.add(12);
		list.add(23);
		list.add(21);
		
		list.stream()
		.distinct()   //remove duplicate emelents
		.filter((i)->{return i%2==0;})
		.map((t)->{return t*2;})  //transfer the elements
		.sorted()  //sort the elements accending 
		.limit(2)  //print first two elemnts
		.skip(1)   //skip first elemts
//		
		.forEach((i)->{System.out.println(i);});
		//System.out.println(list.stream().findFirst());
//		.collect(Collectors.toList());  //give stream elements and store in the list
//		System.out.println(l1);

	}

}
