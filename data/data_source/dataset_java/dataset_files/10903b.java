public class GPTCloneBench  {

 public VV remove(String key)  {
	
    synchronized(lock)  {
		
        if (!cache.containsKey(key))
            return null;
			
        else 
            return cache.remove(key).payload;
			
    
		}

	}


}