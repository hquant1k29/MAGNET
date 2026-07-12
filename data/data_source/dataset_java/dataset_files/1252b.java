public class GPTCloneBench  {

  public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        map.replace (key, val);
			
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        removeOldest();
			
    
		}
    synchronized (this)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}

	}


}