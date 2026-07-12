public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
   synchronized (this)  {
		
      while(currentSize >= maxSize)  {
			
         freeSpace();
				
      
			}
      if (!map.containsKey (key))  {
			
         queue.add (key);
				
         map.put (key, val);
				
         currentSize++;
				
      
			}
   
		}

	}


}