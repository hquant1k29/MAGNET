public class GPTCloneBench  {

public boolean add(P producer, E item)  {
	
    synchronized (this)  {
		
        queues.computeIfAbsent(producer, p -> new PriorityBlockingQueue<>()).add(item);
			
    
		}
    added.signalAll();
		
    return true;
		

	}


}