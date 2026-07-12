public class GPTCloneBench  {

 public synchronized void run ()  {
	
    if (! this.endless)  {
		
        if (repeat > 0)  {
			
            runnable.run();
				
            repeat--;
				
        
			} else  {
			
            taskControl.abort(false);
				
        
			}
    
		} else  {
		
        runnable.run();
			
    
		}

	}


}