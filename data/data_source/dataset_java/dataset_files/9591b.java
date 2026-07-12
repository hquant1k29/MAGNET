public class GPTCloneBench  {

public void run ()  {
	
    int i = 2;
		
    while (i < 50)  {
		
        if (s.getState () == 1)  {
			
            System.out.println ("t2 " + i);
				
            s.setState (2);
				
            i = i + 3;
				
            s.notifyAll ();
				
        
			} else  {
			
            try  {
				
                s.wait ();
					
            
				} catch (InterruptedException e)  {
				
                e.printStackTrace ();
					
            
				}
        
			}
    
		}

	}


}