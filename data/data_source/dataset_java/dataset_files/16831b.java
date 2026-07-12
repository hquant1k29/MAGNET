public class GPTCloneBench  {

public synchronized void run ()  {
	
    if (! this.neverEnding)  {
		
        if (revolutions > 0)  {
			
            activity.run();
				
            revolutions--;
				
        
			} else  {
			
            overseer.disconnect(false);
				
        
			}
    
		} else  {
		
        activity.run();
			
    
		}

	}


}