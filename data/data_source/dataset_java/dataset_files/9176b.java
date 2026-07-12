public class GPTCloneBench  {

 public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        return;
			
    
		}
    while (currentSize + val.getSize() >= maxSize)  {
		
        freeSpace ();
			
    
		}
    synchronized (this)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize += val.getSize();
			
    
		}

	}


}