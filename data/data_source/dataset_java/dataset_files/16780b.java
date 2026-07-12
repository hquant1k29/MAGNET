public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (bar.isNotDestroyed() && bar.getShell().isNotDestroyed())  {
			
            int currSize = bar.getShell().getSize().y;
				
            if (currSize == orgSize[0])  {
				
                bar.getShell().rearrange(true);
					
                bar.getShell().rescale(true);
					
            
				}
        
			}
    
		}

	}


}