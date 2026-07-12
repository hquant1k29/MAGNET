public class GPTCloneBench  {

public void run ()  {
	
    int i = 4;
		
    while (i <= 200)  {
		
         synchronized (s)  {
			 
            while (s.getState() != 2)  {
				
                try  {
					
                    s.wait();
						
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace ();
						
                
					}
            
				}
            if (s.getState() == 2) System.out.println("t1 "+i);
				 
            s.setState(4);
				
            i *= 2;
				 
            s.notifyAll ();
				
        
			}
    
		}

	}


}