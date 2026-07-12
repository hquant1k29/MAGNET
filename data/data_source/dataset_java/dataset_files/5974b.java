public class GPTCloneBench  {

public void run ()  {
	
    synchronized (lock)  {
		
        if (bar != null && bar.getShell () != null
            && !bar.isDisposed () && !bar.getShell ().isDisposed ())  {
			
            int newYSize = bar.getShell ().getSize ().y;
				
            if (newYSize != orgSize [0])  {
				
                return;
					
            
				} else  {
				
                bar.getShell ().layout (true);
					
                bar.getShell ().pack (true);
					
            
				}
        
			}
    
		}

	}


}