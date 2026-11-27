package basicjava;

import java.util.HashMap;

public class list12 {

	public static void main(String[] args) {
		
		
		int[]list= {10,20,30,10,10,40,20,30,10,20,30};
		
		
		
		
		HashMap<Integer,Integer>mp=new HashMap<Integer,Integer>();
		
		for(int i=0;i<list.length;i++) {
			
			if(mp.containsKey(list[i])) {
				
				int freq=mp.get(list[i])+1;
				mp.put(list[i], freq);
				
				
				
			}else {
				
				mp.put(list[i], 1);  //10=1
			}
		}
		System.out.println(mp);
		
		

	}

}
