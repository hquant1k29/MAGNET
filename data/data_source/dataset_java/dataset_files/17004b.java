public class GPTCloneBench  {

public boolean add (P producer, E item)  {
	
    queues.computeIfAbsent(producer, p -> new PriorityBlockingQueue<>()).add(item);
		
    added.signalAll ();
		
    return true;
		

	}


}