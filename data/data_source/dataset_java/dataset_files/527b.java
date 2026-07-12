public class GPTCloneBench  {

  public void put (Key key, Value val)  {
	
    if (map.containsKey (key))  {
		
        return;
			
    
		}
    while (currentSize >= maxSize)  {
		
        pruneStaleEntries();
			
    
		}
    synchronized (this)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize ++;
			
    
		}

	}


}