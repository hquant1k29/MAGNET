public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        put (key, val);
			
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        freeSpace ();
			
    
		}
    synchronized (this)  {
		
        if(queue.contains(key))  {
			
            map.put (key, val);
				
            currentSize ++;
				
        
			} else  {
			
            queue.add (key);
				
            map.put (key, val);
				
            currentSize ++;
				
        
			}
    
		}

	}


}