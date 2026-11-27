package collections;

import java.util.HashMap;

public class seventh {

	public static void main(String[] args) {
		
//		int[]list= {10,20,10,30,20,30,10,30,20,10,30,10,20,10,20,30,30};
//		
//		HashMap<Integer,Integer>mp=new HashMap<Integer,Integer>();
//		
//		for(int i=0;i<list.length;i++) {
//			
//			if(mp.containsKey(list[i])) {
//				int freq=mp.get(list[i])+1;
//				mp.put(list[i], freq);
//			}
//			else {
//				mp.put(list[i], 1);
//			}
//		}
//		System.out.println(mp);
		
		String s= "welcometosolapur";
		
		HashMap<Character,Integer>mp=new HashMap<Character,Integer>();
		
		for(int i=0;i<s.length();i++) {
			
			char ch=s.charAt(i);
			
			if(mp.containsKey(ch)) {
				
				int freq=mp.get(ch)+1;
				mp.put(ch, freq);
			}else {
				mp.put(ch, 1);
			}
		}
		System.out.println(mp);

	}

}
