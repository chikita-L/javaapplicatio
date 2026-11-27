package basicjava;

import java.util.HashMap;

public class freq123 {

	public static void main(String[] args) {
		
		String s="ABC abc ABC ABC ABC abc abc abc abc ABC";
		
		String[]arr=s.split(" ");
		
		HashMap<String,Integer>mp=new HashMap<String,Integer>();
		
		for(int i=0;i<arr.length;i++) {
			
			if(mp.containsKey(arr[i])) {  
				
				int freq=mp.get(arr[i])+1;
				mp.put(arr[i], freq);
			}else {
				
				mp.put(arr[i], 1);
			}
		}
		System.out.println(mp);

	}

}
