public class GPTCloneBench  {

public void run()  {
	
    final String threadName = Thread.currentThread().getName();
		
    try  {
		
        performLocking(threadName, first, "locked first lock");
			
        latch.await();
			
        performLocking(threadName, second, "attempting to lock second lock");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException(e);
			
    
		}

	}


}