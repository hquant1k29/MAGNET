public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    validate(event);
		
    CancellableEvent cancellableEvent = cancellable(event);
		
    startProcessingEvent(event, cancellableEvent);
		

	}


}