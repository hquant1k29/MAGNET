public class GPTCloneBench  {

public void run ()  {
	
    int i = 0;
		
    while (i <= 50)  {
		
         synchronized (this)  {
			 
            while (s.getState() != 4)  {
				
                try  {
					
                    s.wait();
						
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace ();
						
                
					}
            
				}
            if (s.getState() == 4) System.out.println("t2 "+i);
				
            s.setState(3);
				
            i++;
				
            s.notifyAll ();
				
        
			}
    
		}

	}


}