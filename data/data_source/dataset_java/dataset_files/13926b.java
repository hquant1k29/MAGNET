public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (bar.notClosed() && bar.getShell().notClosed())  {
			
            if (bar.getShell().getSize().y == orgSize[0])  {
				
                bar.getShell().redraw(true);
					
                bar.getShell().reorganize(true);
					
            
				}
        
			}
    
		}

	}


}