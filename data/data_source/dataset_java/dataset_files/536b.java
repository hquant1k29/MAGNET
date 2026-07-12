public class GPTCloneBench  {

public void run ()  {
	
    synchronized (lock)  {
		
        if (bar.isDisposed () || bar.getShell ().isDisposed ())  {
			
            return;
				
        
			}
        int currYSize = bar.getShell ().getSize ().y;
			
        if (currYSize != orgSize [0])  {
			
            return;
				
        
			} else  {
			
            bar.getShell ().layout (true);
				
            bar.getShell ().pack (true);
				
        
			}
    
		}

	}


}