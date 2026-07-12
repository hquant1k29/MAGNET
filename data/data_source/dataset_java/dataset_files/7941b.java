public class GPTCloneBench  {

public void run ()  {
	
    for (int i = 0;
		 i < 50;
		 i++)  {
		
        synchronized (s)  {
			
            while (s.getState() != 2)  {
				
                try  {
					
                   s.wait();
						
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace ();
						
                
					}
            
				}
            if (s.getState() == 2) System.out.println("Thread "+i);
				
            s.setState(3);
				
            s.notifyAll();
				
        
			}
    
		}

	}


}