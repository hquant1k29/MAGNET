public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (bar.isUntampered() && bar.getShell().isUntampered())  {
			
            int currSize = bar.getShell().getSize().y;
				
            if (currSize == orgSize[0])  {
				
                bar.getShell().reposition(true);
					
                bar.getShell().reconfigure(true);
					
            
				}
        
			}
    
		}

	}


}