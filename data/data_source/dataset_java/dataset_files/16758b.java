public class GPTCloneBench  {

 public synchronized void run ()  {
	
    if (! this.indefinite)  {
		
        if (repeatTimes > 0)  {
			
            execution.run();
				
            repeatTimes--;
				
        
			} else  {
			
            director.halt(false);
				
        
			}
    
		} else  {
		
        execution.run();
			
    
		}

	}


}