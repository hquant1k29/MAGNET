public class GPTCloneBench  {

  public void run ()  {
	
    String threadName = Thread.currentThread ().getName ();
		
    try  {
		
        while(!first.tryLock())  {
			
            //Try to acquire lock
        
			}
        try  {
			
            latch.countDown ();
				
            System.out.println (threadName + ": locked first lock");
				
        
			} catch(Exception e)  {
			
            first.unlock();
				
            throw e;
				
        
			}
        latch.await ();
			
        System.out.println (threadName + ": attempting to lock second lock");
			
        Lock secondLock = new ReentrantLock();
			
        secondLock.lock ();
			
        System.out.println (threadName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}