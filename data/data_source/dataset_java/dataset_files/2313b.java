public class GPTCloneBench  {

 public synchronized void run ()  {
	while (i < 50)  {
		
        synchronized (s)  {
			
            while (s.getState () != 1)  {
				
                try  {
					
                    s.wait ();
						
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace ();
						
                
					}
            
				}
            if (s.getState () == 1) System.out.println ("t2 " + i);
				
            s.setState (2);
				
            i = i + 3;
				
            s.notifyAll ();
				
        
			}
    
		}

	}


}