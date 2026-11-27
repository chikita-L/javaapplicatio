package Array;

public class a3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int counter=0;
		
		
		int[]arr= {1,3,5,0,2,0,0,0,8,0};
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]==0) {
				
				counter++;
			}
			
			
		}
		System.out.println("zero:"+counter);
		

	}

}
