public class GPTCloneBench  {

 public VV remove(String key)  {
	
    synchronized(lock)  {
		
        return Optional.ofNullable(cache.remove(key)).map(item -> item.payload).orElse(null);
			
    
		}

	}


}