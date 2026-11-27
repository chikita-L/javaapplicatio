package basicjava;

import java.util.HashMap;

public class freq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="ABC abc ABC ABC ABC abc abc abc";
		
		String[]arr=s.split(" ");
		HashMap<String,Integer>mp=new HashMap<String,Integer>();    //arr[ABC]+1=1  arr[abc]+1=1 
		
		for(int i=0;i<arr.length;i++) {
			
			if(mp.containsKey(arr[i])) {  //check the hashmap in  ABC or not  false run else block 
			int freq=mp.get(arr[i])+1;
			mp.put(arr[i], freq);
			}
			else {
				mp.put(arr[i], 1);
			}
		}
		System.out.println(mp);

	}

}
