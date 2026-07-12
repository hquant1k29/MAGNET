public class GPTCloneBench  {

  public void run ()  {
	
    String threadName = Thread.currentThread ().getName ();
		
    try  {
		
        first.lock ();
			
        latch.countDown ();
			
        System.out.println (threadName + ": locked first lock");
			
        latch.await ();
			
        while (true)  {
			
            if(second.tryLock())  {
				
                System.out.println (threadName + ": attempting to lock second lock");
					
                break;
					
            
				}
        
			}
        System.out.println (threadName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}