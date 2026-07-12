public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
   map.put(key, val);
		
   if (map.containsKey(key))  {
		
      return;
			
   
		}
   while (currentSize >= maxSize)  {
		
      freeSpace();
			
   
		}
   queue.add(key);
		
   currentSize++;
		

	}


}