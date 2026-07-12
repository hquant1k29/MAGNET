public class GPTCloneBench  {

 public VV remove (String key)  {
	
    synchronized (lock)  {
		
        if (cache.containsKey(key))  {
			
            Item < VV > item = cache.remove(key);
				
            if (item != null)  {
				
                return item.payload;
					
            
				}
        
			}
        return null;
			
    
		}

	}


}