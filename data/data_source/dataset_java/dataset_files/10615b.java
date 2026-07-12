public class GPTCloneBench  {

 public void dispatchEvent (Event event)  {
	
    if (event == null)
        throw new IllegalArgumentException ("event cannot be null");
		
    boolean cancellable = false;
		
    CancellableEvent cancellableEvent = null;
		
    if (event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
        cancellable = true;
			
    
		}
    if (cancellableEvent != null && !cancellableEvent.isCancelled ())
        throw new IllegalArgumentException ("cancellable event must be cancelled");
		
    fireEvents (false, event, cancellableEvent, cancellable);
		
    fireEvents (true, event, cancellableEvent, cancellable);
		

	}


}