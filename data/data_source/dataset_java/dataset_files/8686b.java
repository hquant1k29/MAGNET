public class GPTCloneBench  {

public void run ()  {
	
    String currentThreadName = Thread.currentThread().getName();
		
    try  {
		
        acquireFirst();
			
        System.out.println(currentThreadName + " got the first lock");
			
        latch.countDown();
			
        latch.await();
			
        acquireSecond();
			
    
		} catch (InterruptedException e)  {
		
        Thread.currentThread().interrupt();
			
    
		}

	}


}