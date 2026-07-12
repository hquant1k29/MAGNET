public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    Objects.requireNonNull(event);
		
    CancellableEvent cancellableEvent = event instanceof CancellableEvent ? (CancellableEvent) event : null;
		
    assert cancellableEvent != null && cancellableEvent.isCancelled() : "Event not cancelled";
		
    fireEvents (false, event, cancellableEvent, cancellableEvent != null);
		
    fireEvents (true, event, cancellableEvent, cancellableEvent != null);
		

	}


}