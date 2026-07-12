public class GPTCloneBench  {

 public void run ()  {
	 synchronized (lock)  {
		
        if (!bar.isDisposed () && !bar.getShell ().isDisposed ())  {
			
            int currSize = bar.getShell ().getSize ().y;
				
            if (currSize == orgSize [0])  {
				
                bar.getShell ().layout (true);
					
                bar.getShell ().pack (true);
					
            
				}
        
			}
    
		}

	}


}