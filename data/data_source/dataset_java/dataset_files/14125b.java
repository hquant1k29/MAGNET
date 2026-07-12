public class GPTCloneBench  {

public synchronized void run ()  {
	
    if (! this.unlimited)  {
		
        if (repeatIndex > 0)  {
			
            runner.run();
				
            repeatIndex--;
				
        
			} else  {
			
            controlUnit.terminate(false);
				
        
			}
    
		} else  {
		
        runner.run();
			
    
		}

	}


}