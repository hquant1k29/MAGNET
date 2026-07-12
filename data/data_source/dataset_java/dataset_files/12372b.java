public class GPTCloneBench  {

 public VV remove (String key)  {
	
    ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
		
    boolean successfulRemove;
		
    lock.readLock().lock();
		
    try  {
		
        successfulRemove = cache.containsKey(key) && cache.remove(key) != null;
			
    
		} finally  {
		
        lock.readLock().unlock();
			
    
		}
    if (successfulRemove)  {
		
        Item < VV > item = cache.remove(key);
			
        return item.payload;
			
    
		}
    return null;
		

	}


}