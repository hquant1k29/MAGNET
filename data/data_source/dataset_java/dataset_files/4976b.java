public class GPTCloneBench  {

public void store (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        store (key, val);
			
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        freeSpace ();
			
    
		}
    synchronized (this)  {
		
        queue.enqueue (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}

	}


}