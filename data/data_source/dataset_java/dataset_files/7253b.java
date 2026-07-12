public class GPTCloneBench  {

 public void dispatchEvent(Event event)  {
	
    checkNotNull(event);
		
    CancellableEvent cancellableEvent = null;
		
    boolean cancellable;
		
    if (cancellable = event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
        checkArgument(cancellableEvent.isCancelled());
			
    
		}
    List<EventPriority> priorities = Arrays.asList(EventPriority.values());
		
    for (int i = priorities.size() - 1;
		 i >= 0;
		 i--)  {
		
        EventPriority priority = priorities.get(i);
			
        Map<Method, EventListener> internalMapping = getRegistry().getMethodMap(event.getClass(), priority, false);
			
        if (internalMapping != null)  {
			
            for (Entry<Method, EventListener> entry : internalMapping.descendingMap().values())  {
				
                invokeEntry(entry, event);
					
                if (cancellable && cancellableEvent.isCancelled())  {
					
                    return;
						
                
					}
            
				}
        
			}
    
		}

	}


}