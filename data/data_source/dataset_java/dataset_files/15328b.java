public class GPTCloneBench  {

public synchronized void run ()  {
	
    if (! this.infinityMode)  {
		
        if (counter > 0)  {
			
            commandInstance.run();
				
            counter--;
				
        
			} else  {
			
            control.shutdown(false);
				
        
			}
    
		} else  {
		
        commandAction.run();
			
    
		}

	}


}