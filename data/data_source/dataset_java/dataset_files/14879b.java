public class GPTCloneBench  {

 public synchronized void run ()  {
	
    if (! this.continuous)  {
		
        if (repeatNum > 0)  {
			
            task.run();
				
            repeatNum--;
				
        
			} else  {
			
            toggle.cancel(false);
				
        
			}
    
		} else  {
		
        task.run();
			
    
		}

	}


}