public class GPTCloneBench  {

public void run ()  {
	
    synchronized (lock)  {
		
        if (bar.getShell ().isDisposed ())  {
			
            return;
				
        
			}
        currentSize [0] = bar.getShell ().getSize ().y;
			
        if (currentSize [0] == orgSize [0])  {
			
            bar.getShell ().layout (true);
				
            bar.getShell ().pack (true);
				
        
			}
    
		}

	}


}