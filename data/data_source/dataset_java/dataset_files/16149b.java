public class GPTCloneBench  {

 public synchronized void run ()  {
	while (i < 50)  {
		
        if (s.getState () == 1)  {
			
            synchronized (s)  {
				
                System.out.println ("t2 " + i);
					
                s.setState (2);
					
                i = i + 3;
					
                s.notifyAll ();
					
            
				}
        
			}
        else  {
			
            try  {
				
                s.wait ();
					
            
				} catch (InterruptedException e)  {
				
                e.printStackTrace ();
					
            
				}
        
			}
    
		}

	}


}