public class GPTCloneBench  {

 public void dispatchEvent(Event event)  {
	
    checkNotNull(event);
		
    CancellableEvent cancellableEvent = null;
		
    boolean cancellable;
		
    if (cancellable = event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
        checkArgument(cancellableEvent.isCancelled());
			
    
		}
    Iterator<EventPriority> priorityIterator = Arrays.stream(EventPriority.values())
            .iterator();
		
    while (priorityIterator.hasNext())
     {
		
        EventPriority priority = priorityIterator.next();
			
        Map<Method, EventListener> internalMapping = getRegistry().getMethodMap(event.getClass(), priority, true);
			
        if (internalMapping != null)  {
			
            for (Entry<Method, EventListener> entry : internalMapping.entrySet())  {
				
                invokeEntry(entry, event);
					
                if (cancellable && cancellableEvent.isCancelled())  {
					
                    return;
						
                
					}
            
				}
        
			}
    
		}

	}


}