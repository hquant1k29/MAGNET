public class GPTCloneBench  {

public boolean add (P producer, E item)  {
	
    lock.lock ();
		
    try  {
		
        added.signalAll ();
			
        return queues.computeIfAbsent(producer, k -> new PriorityBlockingQueue<>()).add(item);
			
    
		} finally  {
		
        lock.unlock ();
			
    
		}

	}


}