public class GPTCloneBench  {

 
public void run ()  {
	
    if (bar.isDisposed () || bar.getShell ().isDisposed ())  {
		
        return;
			
    
		}
    synchronized (lock)  {
		
    bar.pack (true);
			
        orgSize [0] = bar.getSize ().y;
			
        currentSize [0] = orgSize [0];
			
    
		}

	}


}