public class GPTCloneBench  {

public void put (Key key, Value val)  {
	
   if (map.containsKey(key))  {
		
      return;
			
   
		}
   freeSpace();
		
   queue.add (key);
		
   map.put (key, val);
		
   currentSize++;
		

	}


}