public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    if(event==null) return;
		
    CancellableEvent cancellableEvent = null;
		
    if (event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
    
		}
    processEvent(event, cancellableEvent);
		

	}


}