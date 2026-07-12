public class GPTCloneBench  {

public boolean add (P producer, E item)  {
	
    lock.lock ();
		
    try  {
		
        if (! queues.containsKey (producer))  {
			
            queues.put (producer, new PriorityBlockingQueue < > ());
				
        
			}
        added.signalAll ();
			
        queues.get (producer).add (item);
			
        return true;
			
    
		} finally  {
		
        lock.unlock ();
			
    
		}

	}


}