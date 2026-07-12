public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    checkNotNull (event);
		
    CancellableEvent cancellableEvent;
		
    boolean cancellable;
		
    if (event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
        cancellable = true;
			
    
		} else  {
		
        cancellableEvent = null;
			
        cancellable = false;
			
    
		}
    fireEvents (false, event, cancellableEvent, cancellable);
		
    fireEvents (true, event, cancellableEvent, cancellable);
		

	}


}