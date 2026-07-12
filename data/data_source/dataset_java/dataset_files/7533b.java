public class GPTCloneBench  {

public void run ()  {
	
    String threadName = Thread.currentThread().getName();
		
    try  {
		
        first.lock();
			
        latch.countDown();
			
        latch.await();
			
        System.out.println(threadName + " is locking...");
			
        second.lock();
			
    
		} catch(InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}