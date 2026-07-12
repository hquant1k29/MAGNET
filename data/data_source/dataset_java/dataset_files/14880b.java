public class GPTCloneBench  {

 public VV remove(String key)  {
	
    synchronized(lock)  {
		
        cache.computeIfPresent(key, (k, item) -> item = null);
			
        return item != null ? item.payload : null;
			
    
		}

	}


}