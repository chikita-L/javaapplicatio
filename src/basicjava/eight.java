package basicjava;

public class eight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="level";
		String t="";
		
		for(int i=s.length()-1;i>=0;i--) {
			
			t=t+s.charAt(i);
			
			
		}
		System.out.println(t);
		if(s.equals(t)) {
			System.out.println("this is palindrome...");
			
			
		}else {
			System.out.println("this is not palindrome...");
			
		}
		

	}

}
