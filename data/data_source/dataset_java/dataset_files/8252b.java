public class GPTCloneBench  {

 public synchronized void run ()  {
	while (i < 50)  {
		
        while (s.getState () != 1)  {
			
            try  {
				
                wait ();
					
            
				} catch (InterruptedException e)  {
				
                e.printStackTrace ();
					
            
				}
        
			}
        synchronized (s)  {
			
           if (s.getState () == 1) System.out.println ("t2 " + i);
				
           s.setState (2);
				
           i = i + 2;
				
           notify ();
				
        
			}
   
		}

	}


}