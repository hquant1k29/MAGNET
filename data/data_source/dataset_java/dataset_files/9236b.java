public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
   if (!map.containsKey(key))  {
		
      while(currentSize >= maxSize)  {
			
         freeSpace();
				
      
			}
      queue.add(key);
			
      map.put(key, val);
			
      currentSize++;
			
   
		} else  {
		
      map.put (key, val);
			
   
		}

	}


}