package methodreference;

import java.util.Optional;

public class op1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//java made any variable made value asu shakate or null asu shakate tya null mule NullPointerException hehu shakate

         //ha  problem kami karnyasati Java 8 made Optional class introduce kela aye
		
//		
//		String name=null;
//		System.out.println(name.length());  //avoid this exception we are using optional class
		
		
		Optional<String>ops=Optional.ofNullable("sona");  //o/p is optional.empty
		System.out.println(ops);
		
		
		//System.out.println(ops.isPresent());
		//System.out.println(ops.isEmpty());
		
		ops.ifPresent((i)->{ System.out.println(i.toUpperCase());});
		System.out.println(ops);
		
		ops.ifPresentOrElse((i)->{System.out.println(i.toUpperCase());},()->{System.out.println("default value..");});
		Optional<String>result=ops.or(()->{return Optional.of("pune");});  //or is supplier
		System.out.println(result);

		
		Optional<String>ops2=ops.filter((i)->{return i.length()>3;});
		System.out.println(ops2);
		
		
		
		

	}

}
