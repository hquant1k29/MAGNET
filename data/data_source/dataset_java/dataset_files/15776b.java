public class GPTCloneBench  {

 public VV remove(String key)  {
	
    Item<VV> item = null;
		
    synchronized(lock)  {
		
        if (cache.containsKey(key))  {
			
            item = cache.remove(key);
				
        
			}
    
		}
    return item != null ? item.payload : null;
		

	}


}