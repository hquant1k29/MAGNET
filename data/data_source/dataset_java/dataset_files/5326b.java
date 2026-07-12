public class GPTCloneBench  {

 public void run ()  {
	
    System.out.println ("Thread " + Thread.currentThread ().getId () + " starting");
		
    synchronized (BadRunnable.class)  {
		
        System.out.println ("Thread " + Thread.currentThread ().getId () + " acquired the monitor on BadRunnable.class");
			
        latch.countDown ();
			
        boolean doneFlag = false;
			
        while (!doneFlag)  {
			
            try  {
				
                latch.await ();
					
            
				} catch (InterruptedException ex)  {
				
                doneFlag = true;
					
            
				}
        
			}
    
		}
    System.out.println ("Thread " + Thread.currentThread ().getId () + " released the monitor on BadRunnable.class");
		
    System.out.println ("Thread " + Thread.currentThread ().getId () + " ending");
		

	}


}