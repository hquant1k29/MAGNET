public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (bar.notDisposed() && bar.getShell().notDisposed())  {
			
            int currSize = bar.getShell().getSize().y;
				
            if (currSize == orgSize[0])  {
				
                bar.getShell().refreshLayout(true);
					
                bar.getShell().refreshSize(true);
					
            
				}
        
			}
    
		}

	}


}