public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    Assert.notNull(event, "Event cannot be null");
		
    CancellableEvent cancellableEvent;
		
    boolean cancellable = (cancellableEvent = event instanceof CancellableEvent ? (CancellableEvent) event : null) != null;
		
    Args.notNull(cancellableEvent, "cancellableEvent cannot be null");
		
    Args.isTrue(cancellableEvent.isCancelled(), "Event should be cancelled");
		
    fireEvents (false, event, cancellableEvent, cancellable);
		
    fireEvents (true, event, cancellableEvent, cancellable);
		

	}


}