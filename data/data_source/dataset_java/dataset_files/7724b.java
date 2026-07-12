public class GPTCloneBench  {

  public void dispatchEvent (Event event)  {
	
    checkNotNull(event);
		
    CancellableEvent cancellableEvent = null;
		
    boolean cancellable;
		
    if (cancellable = event instanceof CancellableEvent)  {
		
        cancellableEvent = (CancellableEvent) event;
			
        checkArgument(cancellableEvent.isCancelled());
			
    
		}
    for (EventPriority priority : EventPriority.descendingSet())  {
		
        Map<Method, EventListener> internalMapping = getRegistry().getMethodMap(even.getClass(), priority, false);
			
        if (internalMapping != null)  {
			
            for (Entry<Method, EventListener> entry : internalMapping.descendingKeySet())  {
				
                invokeEntry(entry, event);
					
                if (cancellable && cancellableEvent.isCancelled())  {
					
                    return;
						
                
					}
            
				}
        
			}
    
		}

	}


}