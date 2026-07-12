public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    validateEvent(event);
		
    CancellableEvent cancellableEvent = getCancellableEvent(event);
		
    invokeEvent(event, true, cancellableEvent);
		
    invokeEvent(event, false, cancellableEvent);
		

	}

}