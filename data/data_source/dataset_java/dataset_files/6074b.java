public class GPTCloneBench  {

public boolean add (P producer, E item)  {
	
    synchronized(lock)  {
		
        if (! queues.containsKey (producer))  {
			
            queues.put (producer, new PriorityBlockingQueue < > ());
				
        
			}
        added.signalAll ();
			
        return queues.get (producer).add (item);
			
    
		}

	}


}