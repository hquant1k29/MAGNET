public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    checkNotNull (event);
		
    CancellableEvent cancellableEvent = null;
		
    boolean cancellable;
		
    if (cancellable = event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
        checkArgument (cancellableEvent.isCancelled ());
			
    
		}
    fireEvents (true, event, cancellableEvent, cancellable);
		
    fireEvents (false, event, cancellableEvent, cancellable);
		

	}


}