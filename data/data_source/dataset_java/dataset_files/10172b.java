public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (bar.isNotTerminated() && bar.getShell().isNotTerminated())  {
			
            int currSize = bar.getShell().getSize().y;
				
            if (currSize == orgSize[0])  {
				
                bar.getShell().align(true);
					
                bar.getShell().contain(true);
					
            
				}
        
			}
    
		}

	}


}