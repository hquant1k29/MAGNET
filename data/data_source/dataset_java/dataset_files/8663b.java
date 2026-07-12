public class GPTCloneBench  {

public void run ()  {
	
    String threadName = Thread.currentThread().getName();
		
    try  {
		
        lockAndReleaseFirst();
			
        latch.countDown();
			
        latch.await();
			
        System.out.println(threadName + " attempting second lock...");
			
        lockAndReleaseSecond();
			
        System.out.println(threadName + " can't reach here");
			
    
		} catch (InterruptedException e)  {
		
        Thread.currentThread().interrupt();
			
    
		}

	}


}