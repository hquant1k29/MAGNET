public class GPTCloneBench  {

public void run()  {
	
    int i = 3;
		
    while (i < 50)  {
		
        while (getState(s) != 2)  {
			
            synchronized (s)  {
				
                try  {
					
                    wait(s);
						
                
					} catch (InterruptedException e)  {
					
                    printStackTrace(e);
						
                
					}
            
				}
        
			}
        synchronized (s)  {
			
            if (getState(s) == 2) println("t3 " + i);
				
            i = i + 3;
				
            setState(s, 3);
				
            notifyAll(s);
				
        
			}
    
		}

	}


}