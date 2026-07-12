public class GPTCloneBench  {

 public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        put (key, val);
			
        return;
			
    
		}
    while (currentSize + val.size() > maxSize)  {
		
        freeSpace ();
			
    
		}
    synchronized (this)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize += val.size();
			
    
		}

	}


}