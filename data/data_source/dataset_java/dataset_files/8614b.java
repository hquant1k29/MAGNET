public class GPTCloneBench  {

public boolean add (P producer, E item)  {
	
    lock.lock ();
		
    try  {
		
        return queues.computeIfAbsent(producer, k -> new PriorityBlockingQueue<>()).add(item);
			
    
		} finally  {
		
        added.signalAll ();
			
        lock.unlock ();
			
    
		}

	}


}