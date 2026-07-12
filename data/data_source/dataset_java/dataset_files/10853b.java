public class GPTCloneBench  {

public boolean add (P producer, E item)  {
	
    boolean isAdded;
		
    synchronized (this)  {
		
        if (! queues.containsKey (producer))  {
			
            queues.put (producer, new PriorityBlockingQueue < > ());
				
        
			}
        added.signalAll ();
			
        isAdded = queues.get (producer).put (item);
			
    
		}
    return isAdded;
		

	}


}