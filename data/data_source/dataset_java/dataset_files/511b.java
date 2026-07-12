public class GPTCloneBench  {

public VV get (String key)  {
	
    synchronized (lock)  {
		
        Item < VV > item = cache.get (key);
			
        if (item != null)  {
			
            return item.payload;
				
        
			} else  {
			
            return null;
				
        
			}
    
		}

	}


}