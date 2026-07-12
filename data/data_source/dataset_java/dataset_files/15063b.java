public class GPTCloneBench  {

 public void dispatchEvent (Event event)  {
	
    Preconditions.checkNotNull(event);
		
    CancellableEvent cancellableEvent = (event instanceof CancellableEvent) 
                                         ? (CancellableEvent) event : null;
		
    processEvent(event, true, cancellableEvent);
		
    processEvent(event, false, cancellableEvent);
		

	}


}