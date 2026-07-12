public class GPTCloneBench  {

 public synchronized void run ()  {
	
    int i = 3;
		
    while (i < 50)  {
		
        while (s.getState () != 2)  {
			
            synchronized (s)  {
				
                s.wait();
					
            
				}
        
			}
        synchronized (s)  {
			
            if (s.getState () == 2) System.out.println ("t3 " + i);
				
            i = i + 3;
				
            s.setState (3);
				
            s.notifyAll ();
				
        
			}
    
		}

	}


}