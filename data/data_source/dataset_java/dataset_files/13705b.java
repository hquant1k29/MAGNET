public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    requireNonNull(event);
		
    CancellableEvent cancellableEvent = castToCancellableEvent(event);
		
    processPriorityEvent(event, Boolean.TRUE, cancellableEvent);
		
    processPriorityEvent(event, Boolean.FALSE, cancellableEvent);
		  

	}


}