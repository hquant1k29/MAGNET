public class GPTCloneBench  {

 public void dispatchEvent (Event event)  {
	
    checkNotNull (event);
		    boolean cancellable;
		
    CancellableEvent cancellableEvent = null;
		
    if (cancellable = (event instanceof CancellableEvent))  {
		
        if (!((CancellableEvent) event).isCancelled ())  {
			
            checkArgument (false, "Cancellable event must be cancelled");
				
            return;
				
        
			}
        cancellableEvent = (CancellableEvent) event;
			
    
		}
    fireEvents (true, event, cancellableEvent, cancellable);
		
    fireEvents (false, event, cancellableEvent, cancellable);
		

	}


}