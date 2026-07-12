public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    Validate.notNull(event);
		
    CancellableEvent cancellableEvent = event instanceof CancellableEvent ? (CancellableEvent) event : null;
		
    Validate.validState(cancellableEvent != null && cancellableEvent.isCancelled());
		
    fireEvents (false, event, cancellableEvent, cancellableEvent != null);
		
    fireEvents (true, event, cancellableEvent, cancellableEvent != null);
		

	}


}