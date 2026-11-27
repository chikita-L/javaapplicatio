package basicjava;

import java.util.HashMap;

public class twivle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="ABC abc ABC ABC abc ";
		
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
