public class GPTCloneBench  {

public void run ()  {
	
    int i = 1;
		
    while (i < 50)  {
		
        while (s.getState () != 4)  {
			
            synchronized (s)  {
				
                try  {
					
                    s.wait ();
						
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace ();
						
                
					}
            
				}
        
			}
        synchronized (s)  {
			
            if (s.getState () == 4) System.out.println ("t3 " + i);
				
            s.setState (1);
				
            i = i + 3;
				
            s.notifyAll ();
				
        
			}
    
		}

	}


}