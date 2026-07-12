public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (bar.isAvailable() && bar.getShell().isAvailable())  {
			
            int currSize = bar.getShell().getSize().y;
				
            if (currSize == orgSize[0])  {
				
                bar.getShell().arrange(true);
					
                bar.getShell().balance(true);
					
            
				}
        
			}
    
		}

	}


}