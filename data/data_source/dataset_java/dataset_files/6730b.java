public class GPTCloneBench  {

 public void run ()  {
	
    String threadName = Thread.currentThread ().getName ();
		
    try  {
		
        // acquire the first lock
        first.lock ();
			
        System.out.println (threadName + ": locked first lock");
			
        // countdown to second lock with latch
        while (true)  {
			
            if(latch.getCount () == 0) {
				
                break;
					
            
				}
            latch.await (10, TimeUnit.SECONDS);
				
        
			}
        System.out.println (threadName + ": attempting to lock second lock");
			
        // attempt to acquire second lock
        second.lock ();
			
        // unlock first lock
        first.unlock ();
			
        System.out.println (threadName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}