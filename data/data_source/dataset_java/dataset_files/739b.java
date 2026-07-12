public class GPTCloneBench  {

public void run ()  {
	
    for (int i = 1;
		 i < 10;
		 i += 2)  {
		
        synchronized (lock)  {
			
            try  {
				
                while (! mode)  {
					
                    lock.wait ();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace ();
					
            
				} finally  {
				
                System.out.println (i);
					
                mode = ! mode;
					
                lock.notifyAll ();
					
            
				}
        
			}
    
		}

	}


}