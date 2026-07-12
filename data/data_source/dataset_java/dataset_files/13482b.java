public class GPTCloneBench  {

 public VV remove (String key)  {
	
    ReentrantLock lock = new ReentrantLock();
		
    lock.lock();
		
    try  {
		
        if (cache.containsKey(key))  {
			
            Item < VV > item = cache.remove(key);
				
            return item.payload;
				
        
			} else  {
			
            return null;
				
        
			}
    
		} finally  {
		
        lock.unlock();
			
    
		}

	}


}