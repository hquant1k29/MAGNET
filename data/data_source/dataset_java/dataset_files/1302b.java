public class GPTCloneBench  {

  public void run ()  {
	
    for (int i = 2;
		
    i <= 10;
		 i++)  {
		
        synchronized (o)  {
			
            try  {
				
                while (i % 2 != 0)  {
					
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