public class GPTCloneBench  {

public void run()  {
	
    System.out.println("Thread " + Thread.currentThread().getId() + " starting");
		
    synchronized(BadRunnable.class)  {
		
        try  {
			
            latch.countDown();
				
            latch.await();
				
        
			} catch(InterruptedException ex)  {
			
            Thread.currentThread().interrupt();
				
        
			}
    
		}
    System.out.println("Thread " + Thread.currentThread().getId() + " ending");
		

	}


}