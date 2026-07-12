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
		
    for (EventPriority priority : priorities)  {
		
        Map<Method, EventListener> internalMapping = getRegistry().getMethodMap(event.getClass(), priority, true);
			
        if (internalMapping != null)  {
			
            internalMapping.entrySet().stream()
                    .sorted(Comparator.comparing(entry -> entry.getValue().getName()))
                    .forEach(entry ->  {
				
                        invokeEntry(entry, event);
					
                        if (cancellable && cancellableEvent.isCancelled())  {
					
                            return;
						
                        
					}
                    
				});
				
        
			}
    
		}

	}


}