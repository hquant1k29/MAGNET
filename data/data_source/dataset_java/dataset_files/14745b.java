public class GPTCloneBench  {

public synchronized void run ()  {
	
    if (! this.eternal)  {
		
        if (roundsLeft > 0)  {
			
            action.run();
				
            roundsLeft--;
				
        
			} else  {
			
            supervisor.finish(false);
				
        
			}
    
		} else  {
		
        action.run();
			
    
		}

	}


}