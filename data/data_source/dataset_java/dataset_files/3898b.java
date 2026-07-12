public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        put (key, val);
			
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        freeSpace ();
			
    
		}
    Object lock = new Object ();
		
    synchronized (lock)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}

	}


}