public class GPTCloneBench  {

public void run ()  {
	
    String threadName = Thread.currentThread ().getName ();
		
    try  {
		
        first.lock ();
			
        System.out.println (threadName + " has locked the first lock");
			
        latch.countDown ();
			
        latch.await ();
			
        second.lock ();
			
        System.out.println (threadName + " has locked the second lock");
			
    
		} catch (InterruptedException e)  {
		
        Thread.currentThread().interrupt();
			
    
		}

	}


}