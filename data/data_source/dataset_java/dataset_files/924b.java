public class GPTCloneBench  {

public void put (String key, Object val)  {
	
    if (map.containsKey (key))  {
		
        put (key, val);
			
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        freeSpace ();
			
    
		}
    synchronized (this)  {
		
        queue.push (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}

	}


}