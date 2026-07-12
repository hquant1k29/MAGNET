public class GPTCloneBench  {

public synchronized void run ()  {
	
    if (! this.runningInfinite)  {
		
        if (loopCounter > 0)  {
			
            function.run();
				
            loopCounter--;
				
        
			} else  {
			
            controller.stop(false);
				
        
			}
    
		} else  {
		
        function.run();
			
    
		}

	}


}