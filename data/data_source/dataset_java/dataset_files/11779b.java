public class GPTCloneBench  {

 public VV remove(String key)  {
	
    Item<VV> item;
		
    synchronized (lock)  {
		
        item = cache.remove(key);
			
    
		}
    return (item != null) ? item.payload : null;
		

	}


}