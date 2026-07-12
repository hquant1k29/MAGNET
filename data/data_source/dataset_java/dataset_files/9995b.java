public class GPTCloneBench  {

 public VV remove(String key)  {
	
    synchronized(lock)  {
		
        Item<VV> item = cache.remove(key);
			
        return item == null ? null : item.payload;
			
    
		}

	}


}