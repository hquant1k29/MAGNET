public class GPTCloneBench  {

 public void dispatchEvent (Event event)  {
	
    if (event != null)  {
		
        CancellableEvent cancellableEvent = null;
			
        boolean cancellable = false;
			
        if (event instanceof CancellableEvent)  {
			
            cancellableEvent = (CancellableEvent) event;
				
            if (cancellableEvent.isCancelled ())  {
				
                cancellable = true;
					
            
				} else  {
				
                throw new IllegalArgumentException ("cancellable event must be cancelled");
					
            
				}
        
			}
        fireEventsThen (true, event, cancellableEvent, cancellable);
			
        fireEventsThen (false, event, cancellableEvent, cancellable);
			
    
		} else  {
		
        throw new IllegalArgumentException ("event cannot be null");
			
    
		}

	}


}