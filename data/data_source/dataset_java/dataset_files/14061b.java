public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    assertEventNotNull(event);
		
    CancellableEvent cancellableEvent = identifyIfCancellable(event);
		
    initiateEventProcessing(event, cancellableEvent);
		

	}


}