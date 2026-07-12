public class GPTCloneBench  {

private void performAction(String message, boolean usesLatch, Runnable runLocking)  {
	
    runLocking.run();
		
    latch.countDown();
		
    System.out.println(Thread.currentThread().getName() + ": " + message);
		
    
    if (usesLatch)  {
		
        try  {
			
            latch.await();
				
        
			} catch (InterruptedException e)  {
			
            throw new RuntimeException (e);
				
        
			}
    
		}

	}


}