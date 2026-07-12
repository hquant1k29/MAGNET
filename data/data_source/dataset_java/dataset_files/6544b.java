public class GPTCloneBench  {

  public void run ()  {
	
    String threadName = Thread.currentThread ().getName ();
		
    try  {
		
        while(true)  {
			
            first.lock();
				
            if(first.tryLock())  {
				
                latch.countDown ();
					
                System.out.println (threadName + ": locked first lock");
					
                break;
					
            
				}
        
			}
        latch.await ();
			
        exLock.lock ();
			
        System.out.println (threadName + ": attempting to lock second lock");
			
        Lock secondLock = new ReentrantLock();
			
        secondLock.lock();
			
        System.out.println (threadName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}