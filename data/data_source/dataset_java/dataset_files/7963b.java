public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    Objects.requireNonNull(event, "Event can't be null");
		
    CancellableEvent cancellableEvent = null;
		
    boolean flag;
		
    if (flag = (event instanceof CancellableEvent))  {
		
        cancellableEvent = (CancellableEvent) event;
			
        Assertions.checkArgument(cancellableEvent.isCancelled(), "Event is not cancelled");
			
    
		}
    fireEvents (false, event, cancellableEvent, flag);
		
    fireEvents (true, event, cancellableEvent, flag);
		

	}


}