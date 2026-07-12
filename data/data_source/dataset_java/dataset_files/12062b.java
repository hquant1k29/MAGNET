public class GPTCloneBench  {

public void run()  {
	
    final String threadName = Thread.currentThread().getName();
		
    try  {
		
        lockAndPrint(threadName, first, "locked first lock");
			
        latch.await();
			
        lockAndPrint(threadName, second, "attempting to lock second lock");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException(e);
			
    
		}

	}


}