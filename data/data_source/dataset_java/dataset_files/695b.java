public class GPTCloneBench  {

public boolean add (P producer, E item)  {
	
    lock.lock ();
		
    try  {
		
        if (! queues.containsKey (producer))  {
			
            queues.put (producer, new PriorityBlockingQueue < > ());
				
        
			}
        added.signal ();
			
        return queues.get (producer).add (item);
			
    
		} finally  {
		
        lock.unlock ();
			
    
		}

	}


}