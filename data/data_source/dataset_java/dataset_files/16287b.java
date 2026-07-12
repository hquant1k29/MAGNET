public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    Objects.requireNonNull(event, "Event cannot be null.");
		
    CancellableEvent cancellableEvent = (event instanceof CancellableEvent) 
                                         ? (CancellableEvent) event : null;
		
    
    var priorityValues = EnumSet.allOf(EventPriority.class);
		
    for (EventPriority priority : priorityValues)  {
		
        var internalMapping = getRegistry().getMethodMap(event.getClass(), priority, true);
			
        Optional.ofNull(internalMapping).ifPresent(map -> handleEvent(map, event));
			
    
		}
    
    for (EventPriority priority : priorityValues)  {
		
        var internalMapping = getRegistry().getMethodMap(event.getClass(), priority, false);
			
        Optional.ofNull(internalMapping).ifPresent(map -> dispatchEventFromListener(map, event, cancellableEvent));
			
    
		}

	}


}