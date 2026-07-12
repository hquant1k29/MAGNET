public class GPTCloneBench  {

public void dispatchEvent (Event event)  {
	
    if(event!=null) {
		
        for (EventPriority priority : EventPriority.values())  {
			
            goThroughMethods(event, priority, true);
				
            goThroughMethods(event, priority, false);
				
        
			}
    
		}else {
		
        System.out.println("Event cannot be null");
			
    
		}

	}


}