package Array;

public class a2 {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="AAABBBCCC";
		
		for(int i=0;i<s.length();i++) {
			
			if(s.charAt(i)=='B') {
				
				System.out.print("*");
			}else {
				System.out.print(s.charAt(i));
			}
		}
		

	}

}
