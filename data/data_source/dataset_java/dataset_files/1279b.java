public class GPTCloneBench  {

  public synchronized void run ()  {
	
    int i = 0;
		
    while (3*i < 47)  {
		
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
			
            if (s.getState () == 2) System.out.println ("t3 " + (3*i));
				
            i++;
				
            s.setState (3);
				
            s.notifyAll ();
				
        
			}
    
		}

	}


}