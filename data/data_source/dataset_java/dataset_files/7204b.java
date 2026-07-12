public class GPTCloneBench  {

public void run ()  {
	
    int i = 2;
		
    do  {
		
        synchronized (s)  {
			
            while (s.getState () != 1)  {
				
                try  {
					
                    s.wait ();
						
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace ();
						
                
					}
            
				}
            if (s.getState () == 1) System.out.println ("Thread " + i);
				 
            s.setState(2);
				
            i += 5;
				
            s.notify();
				
        
			}
    
		} while (i <= 55);
		

	}


}