public class GPTCloneBench  {

 public void run ()  {
	
    String threadName = Thread.currentThread ().getName ();
		
    try  {
		
        // acquire the first lock
        first.lock ();
			
        System.out.println (threadName + ": locked first lock");
			
        // countdown to second lock with latch
        AtomicInteger count = new AtomicInteger (0);
			
        count.getAndIncrement ();
			
        latch.await (10, TimeUnit.SECONDS);
			
        if (count.intValue ()== 0)  {
			
            second.lock ();
				
        
			}
        System.out.println (threadName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}