public class GPTCloneBench  {

 public VV remove(String key)  {
	
    synchronized (lock)  {
		
        if(cache.containsKey(key))
            return cache.remove(key).payload;
			
        else return null;
			
    
		}

	}


}