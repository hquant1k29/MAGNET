public class GPTCloneBench  {

 public void dispatchEvent (Event event)  {
	
    if (event != null)  {
		
        boolean cancellable = false;
			
        CancellableEvent cancellableEvent = null;
			
        if (event instanceof CancellableEvent)  {
			
            cancellableEvent = (CancellableEvent) event;
				
            if (cancellableEvent.isCancelled ())  {
				
                cancellable = true;
					
            
				} else  {
				
                throw new IllegalArgumentException ("cancellable event must be cancelled");
					
            
				}
        
			}
        fireEvents (true, event, cancellableEvent, cancellable);
			
        fireEvents (false, event, cancellableEvent, cancellable);
			
    
		} else  {
		
        throw new IllegalArgumentException ("event cannot be null");
			
    
		}

	}


}