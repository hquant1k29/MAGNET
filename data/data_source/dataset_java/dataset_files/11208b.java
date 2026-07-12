public class GPTCloneBench  {

 public synchronized void run ()  {
	while (true)  {
		
		synchronized (s)  {
			
		    if (s.getState () == 1)  {
				
		        System.out.println ("t2 " + i);
					
		        s.setState (2);
					
		        i = i + 3;
					
		        s.notifyAll ();
					
		        break;
					
		    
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


}