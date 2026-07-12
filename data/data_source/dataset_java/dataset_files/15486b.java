public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if( !bar.onDisposal() && !bar.getShell().onDisposal() )  {
			
            int currSize = bar.getShell().getSize().y;
				
            if (currSize == orgSize[0])  {
				
                bar.getShell().relayout(true);
					
                bar.getShell().resize(true);
					
            
				}
        
			}
    
		}

	}


}