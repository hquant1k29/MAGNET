public class GPTCloneBench  {

public synchronized void run ()  {
	
    if (! this.inexhaustible)  {
		
        if (sequenceCounter > 0)  {
			
            operation.run();
				
            sequenceCounter--;
				
        
			} else  {
			
            operator.interrupt(false);
				
        
			}
    
		} else  {
		
        operation.run();
			
    
		}

	}


}