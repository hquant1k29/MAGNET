public class GPTCloneBench  {

 public void run ()  {
	
    System.out.println ("Thread " + Thread.currentThread ().getId () + " starting");
		
    synchronized (BadRunnable.class)  {
		
        System.out.println ("Thread " + Thread.currentThread ().getId () + " acquired the monitor on BadRunnable.class");
			
        latch.countDown ();
			 
        long startTime = System.nanotime();
			
        long timeout = 3000;
			 
        while (System.nanotime() - startTime < timeout)  {
			
            if (latch.getCount() == 0)  {
				
                break;
					 
            
				}
            try  {
				
                latch.await ();
					
            
				} catch (InterruptedException ex)  {
				
                //Handle exception
            
				} 
        
			}   
    
		}
    System.out.println ("Thread " + Thread.currentThread ().getId () + " released the monitor on BadRunnable.class");
		
    System.out.println ("Thread " + Thread.currentThread ().getId () + " ending");
		

	}


}