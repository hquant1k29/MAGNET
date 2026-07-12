public class GPTCloneBench  {

  public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        map.put(key, val);
			
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        clearSpace ();
			
    
		}
    synchronized (this)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}

	}


}