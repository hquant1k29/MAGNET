public class GPTCloneBench  {

 public VV remove(String key)  {
	
    synchronized(lock)  {
		
        return cache.containsKey(key) ? cache.remove(key).payload : null;
			
    
		}

	}


}