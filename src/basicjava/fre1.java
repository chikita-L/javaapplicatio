package basicjava;

import java.util.HashMap;

public class fre1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String t="anananamp";
		
		
		
		HashMap<Character,Integer>mp=new HashMap<Character,Integer>();
		
		for(int i=0;i<t.length();i++) {
			char ch=t. charAt(i);
			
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
