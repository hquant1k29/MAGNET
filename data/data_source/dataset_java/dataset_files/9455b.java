public class GPTCloneBench  {

public void run ()  {
	
    int i = 0;
		
    while (i <= 10)  {
		
        synchronized (o)  {
			
            try  {
				
                if (turn)  {
					
                    o.wait ();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace ();
					
            
				} finally  {
				
                System.out.println (i);
					
                turn = ! turn;
					
                o.notifyAll ();
					
            
				}
        
			}
        i += 2;
			
    
		}

	}


}