public class GPTCloneBench  {

public void run ()  {
	
    synchronized (lock)  {
		
        if (!bar.isDisposed () && !bar.getShell ().isDisposed ())  {
			
            currentSize [0] = bar.getShell ().getSize ().y;
				
            if (currentSize [0] == orgSize [0])  {
				
                bar.getShell ().layout (true);
					
                bar.getShell ().pack (true);
					
            
				}
        
			}
    
		}

	}


}