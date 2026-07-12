public class GPTCloneBench  {

 public void dispatchEvent(Event event)  {
	
    checkNotNull(event);
		
    CancellableEvent cancellableEvent = null;
		
    boolean cancellable;
		
    if (cancellable = event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
        checkArgument(cancellableEvent.isCancelled());
			
    
		}
    EventPriority[] priorities = EventPriority.values();
		
    for (int i = priorities.length - 1;
		 i >= 0;
		 i--)  {
		
        EventPriority priority = priorities[i];
			
        Map<Method, EventListener> internalMapping = getRegistry().getMethodMap(event.getClass(), priority, false);
			
        if (internalMapping != null)  {
			
            internalMapping.entrySet().forEach(entry ->  {
				
                invokeEntry(entry, event);
					
                if (cancellable && cancellableEvent.isCancelled())  {
					
                    return;
						
                
					}
            
				});
				
        
			}
    
		}

	}


}