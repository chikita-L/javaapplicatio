package basicjava;

public class nine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="   shashikumar  ";
		String t="chikita";
		String c="  ";
		
		System.out.println(s.length());
		System.out.println(s.startsWith("h"));
		System.out.println(s.endsWith("r"));
		System.out.println(s.concat(t));
		System.out.println(s.indexOf("k"));
		System.out.println(t.charAt(6));
		System.out.println(s.contains("ku"));
		System.out.println(c.isEmpty());
		System.out.println(c.isBlank());
		System.out.println(s.stripLeading());
		

	}

}
