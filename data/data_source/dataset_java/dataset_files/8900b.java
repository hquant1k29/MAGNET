public class GPTCloneBench  {

public synchronized void run ()  {
	
    int i = 2;
		
    while (i < 50)  {
		
        while (s.getState () != 1)  {
			
            synchronized (s)  {
				
                s.wait ();
					
            
				}
        
			}
        synchronized (s)  {
			
            System.out.println ("t2 " + i);
				
            s.setState (2);
				
            i += 3;
				
        
			}
        synchronized (s)  {
			
            s.notifyAll ();
				
        
			}
    
		}

	}


}