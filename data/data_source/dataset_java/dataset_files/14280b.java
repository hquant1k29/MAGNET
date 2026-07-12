public class GPTCloneBench  {

 public VV remove(String key)  {
	
    synchronized(lock)  {
		
        var item = cache.remove(key);
			
        return item != null ? item.payload : null;
			
    
		}

	}


}