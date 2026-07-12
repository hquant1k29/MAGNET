public class GPTCloneBench  {

 public void put (K key, V val)  {
	
    ListNode < K > ln = queue.add (key);
		
    ValueHolder < K, V > rv = new ValueHolder < K, V > (val, ln);
		
    while (currentSize > maxSize)  {
		
        freeSpace ();
			
    
		}
    if (map.containsKey (key))  {
		
        get (key);
			
        return;
			
    
		}
    map.put (key, rv);
		
    currentSize ++;
		

	}


}