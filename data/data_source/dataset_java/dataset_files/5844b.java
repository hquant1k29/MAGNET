public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        put (key, val);
			
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        freeSpace ();
			
    
		}
    Semaphore lock = new Semaphore (1);
		
    lock.acquire ();
		
    queue.add (key);
		
    map.put (key, val);
		
    currentSize ++;
		
    lock.release ();
		

	}


}