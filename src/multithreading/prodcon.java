package multithreading;
import java.util.ArrayList;

public class prodcon {

	public static void main(String[] args) {
		
		SharedResource sr=new SharedResource();
		
		Thread pt=new Thread(()->{
			
			
			while(true) {
				
				try {
					sr.Producer();
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
				
				try {
					
					Thread.sleep(1000);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		Thread ct=new Thread(()->{
			
			while(true) {
				
				try {
					sr.Consumer();
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
				
				try {
					
					Thread.sleep(2000);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		pt.start();
		ct.start();
		
		
		

	}

}

class SharedResource{
	
	
	
	ArrayList<Integer>arr=new ArrayList<Integer>();
	
	int counter=1;
	
	
	
	public  synchronized void Producer() throws InterruptedException {
		
		
		while(arr.size()>=10) {
			
			System.out.println("memory full...");
			
			wait();
			
			
		}
		System.out.println("elements add..");
		arr.add(counter++);
		
		System.out.println("notify the consumer");
		
		notify();
		
		
		
	}
	
	public  synchronized void Consumer()  throws InterruptedException {
		
		while(arr.isEmpty()) {
			
			System.out.println("memory empty...");
			wait();
		}
		
		System.out.println("element removes");
		System.out.println(arr.remove(0));
		
		System.out.println("notify the producer");
		
		notify();
		
		
	}
}


