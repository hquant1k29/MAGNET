public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    if(event!=null) {
		
        CancellableEvent cancellableEvent = (event instanceof CancellableEvent) ? (CancellableEvent) event : null;
			
        for (EventPriority priority : EventPriority.values())  {
			
            executePriorityEvent(event, priority, true, cancellableEvent);
				
            executePriorityEvent(event, priority, false, cancellableEvent);
				
        
			}
    
		}else {
		
        throw new IllegalArgumentException("Null Event");
			
    
		}

	}


}