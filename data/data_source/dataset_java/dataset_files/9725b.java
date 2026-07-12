public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
    
    while (currentSize >= maxSize) 
        freeSpace ();
		
    map.remove(key);
		    synchronized (this)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}

	}


}