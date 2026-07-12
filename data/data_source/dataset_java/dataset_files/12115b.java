public class GPTCloneBench  {

 public VV remove (String key)  {
	
    ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
		
    lock.readLock().lock();
		
    if (cache.containsKey(key))  {
		
        try  {
			
            lock.writeLock().lock();
				
            Item < VV > item = cache.remove(key);
				
            return item.payload;
				
        
			} finally  {
			
            lock.writeLock().unlock();
				
        
			}
    
		} else  {
		
        lock.readLock().unlock();
			
        return null;
			
    
		}

	}


}