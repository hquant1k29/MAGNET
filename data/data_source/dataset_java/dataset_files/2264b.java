public class GPTCloneBench  {

 public VV remove (String key)  {
	
    if (cache.containsKey(key))  {
		
        synchronized(lock)  {
			
            Item < VV > item = cache.remove(key);
				
            return item.payload;
				
        
			}
    
		} else  {
		
        return null;
			
    
		}

	}


}