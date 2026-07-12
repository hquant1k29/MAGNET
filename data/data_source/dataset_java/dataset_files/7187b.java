public class GPTCloneBench  {

 public void put (Key key, Value val)  {
	
    if (map.containsKey(key))  {
		
        if (Objects.equals(val, map.get(key)))  {
			
            return;
				
        
			}
        else  {
			
            freeSpace();
				
        
			}
    
		}
    if (map.size() < maxSize)  {
		
        synchronized (this)  {
			
            queue.add (key);
				
            map.put (key, val);
				
            currentSize ++;
				
            return;
				
        
			}
    
		}
    else  {
		
        freeSpace ();
			
        put (key, val);
			
    
		}

	}


}