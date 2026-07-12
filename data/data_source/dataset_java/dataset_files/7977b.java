public class GPTCloneBench  {

public void run()  {
	
    System.out.println("Thread " + Thread.currentThread().getId() + " starting");
		
    boolean status = true;
		
    do  {
		
        synchronized(BadRunnable.class)  {
			
            latch.countDown();
				
            try  {
				
                latch.await();
					
            
				} catch(InterruptedException ex)  {
				
                status = false;
					
            
				}
        
			}
    
		} while(status);
		
    System.out.println("Thread " + Thread.currentThread().getId() + " ending");
		

	}


}