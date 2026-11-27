package Array;

public class a1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[]arr= {12,23,45,10,21,10,10,23};
		
		int largest=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>largest) {
				
				largest=arr[i];
			}
			
			
			}
		System.out.println("largest is:"+largest);
		}

	}


