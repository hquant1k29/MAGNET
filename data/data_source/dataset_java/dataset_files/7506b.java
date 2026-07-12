public class GPTCloneBench  {

public boolean add(P producer, E item)  {
	
    lock.lock();
		
    try  {
		
        queues.merge(producer, new PriorityBlockingQueue<>(Collections.singletonList(item)), (q, nq) ->  {
			
            q.add(item);
				
            return q;
				
        
			});
			
        added.signalAll();
			
        return true;
			
    
		} finally  {
		
        lock.unlock();
			
    
		}

	}


}