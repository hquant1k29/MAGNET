public class GPTCloneBench  {

  public void run ()  {
	
    for (int i = 1;
		
    i <= 10;
		 i++)  {
		
        synchronized (o)  {
			
            try  {
				
                while (i % 2 != 1)  {
					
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
    
		}

	}


}