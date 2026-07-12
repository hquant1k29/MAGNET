public class GPTCloneBench  {

public synchronized void run ()  {
	
    int i = 3;
		
    while (i < 50)  {
		
        while (s.getState () != 2)  {
			
            synchronized (s)  {
				
                try  {
					
                    s.wait ();
						
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace ();
						
                
					}
            
				}
        
			}
        synchronized (s)  {
			
            if (s.getState () == 2) System.out.println ("t4 " + i);
				
            i = i + 4;
				
            s.setState (3);
				
            s.notifyAll ();
				
        
			}
    
		}

	}


}