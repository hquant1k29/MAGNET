public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (bar.isActive() && bar.getShell().isActive())  {
			
            if (bar.getShell().getSize().y == orgSize[0])  {
				
                bar.getShell().layout(true);
					
                bar.getShell().pack(true);
					
            
				}
        
			}
    
		}

	}


}