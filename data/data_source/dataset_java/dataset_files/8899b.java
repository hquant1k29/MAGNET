public class GPTCloneBench  {

 public void run ()  {
	
    System.out.println ("Thread " + Thread.currentThread ().getId () + " starting");
		
    synchronized (BadRunnable.class)  {
		
        System.out.println ("Thread " + Thread.currentThread ().getId () + " acquired the monitor on BadRunnable.class");
			
        latch.countDown ();
			
        Runnable monitorChecker = new Runnable()  {
			
            public void run()  {
				
                while (latch.getCount() > 0 && !Thread.currentThread().isInterrupted())  {
					
                    try  {
						
                        latch.await ();
							
                    
						} catch (InterruptedException ex)  {
						
                        break;
							
                    
						}
                
					}
            
				}
        
			};
        new Thread(monitorChecker).start();
			
    
		}
    System.out.println ("Thread " + Thread.currentThread ().getId () + " released the monitor on BadRunnable.class");
		
    System.out.println ("Thread " + Thread.currentThread ().getId () + " ending");
		

	}


}