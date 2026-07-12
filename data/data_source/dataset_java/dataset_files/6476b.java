public class GPTCloneBench  {

public void run ()  {
	
    String threadName = Thread.currentThread().getName();
		
    first.lock();
		
    latch.countDown();
		
    try  {
		
        latch.await();
			
        second.lock();
			
        System.out.println(threadName + " unreachable message");
			
    
		} catch(InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}