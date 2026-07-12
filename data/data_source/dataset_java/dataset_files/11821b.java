public class GPTCloneBench  {

public boolean add(P producer, E item)  {
	
    synchronized (this)  {
		
        if (queues.get(producer) == null)  {
			
            queues.put(producer, new PriorityBlockingQueue <> ());
				
        
			}
    
		}
    added.signalAll();
		
    return queues.get(producer).offer(item);
		  

	}


}