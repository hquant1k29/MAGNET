public class GPTCloneBench  {

 public void put (Key key, Value val)  {
	
    if (map.containsKey(key) || currentSize + val.getSize() >= maxSize)  {
		
        return;
			
    
		}
    synchronized (this)  {
		
        queue.add (key);
			
        map.put (key, val);
			
        currentSize += val.getSize();
			
    
		}

	}


}