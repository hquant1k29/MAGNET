public class GPTCloneBench  {

 public synchronized void run ()  {
	
    if (! this.unending)  {
		
        if (repeatCount > 0)  {
			
            process.run();
				
            repeatCount--;
				
        
			} else  {
			
            handler.breakLoop(false);
				
        
			}
    
		} else  {
		
        process.run();
			
    
		}

	}


}