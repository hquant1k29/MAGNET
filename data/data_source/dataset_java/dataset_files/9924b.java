public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
    if (map.containsKey (key)) 
        return;
		
    while (currentSize >= maxSize) 
        freeSpace ();
		
    synchronized (this)  {
		
        map.remove(key);
			
        queue.add (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}
	}


}