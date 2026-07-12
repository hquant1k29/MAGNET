public class GPTCloneBench  {

public void run()  {
	
    System.out.println("Thread " + Thread.currentThread().getId() + " starting");
		
    synchronized(BadRunnable.class)  {
		
        latch.countDown();
			
        do  {
			
            try  {
				
                latch.await();
					
            
				} catch(InterruptedException ex)  {
				
                Thread.currentThread().interrupt();
					 
            
				}
        
			} while(Thread.interrupted());
			   
    
		}
    System.out.println("Thread " + Thread.currentThread().getId() + " ending");
		

	}


}