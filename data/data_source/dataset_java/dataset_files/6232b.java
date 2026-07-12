public class GPTCloneBench  {

 public synchronized void run ()  {
	
    try  {
		
        while (true)  {
			
            System.out.println (info);
				 
            LockSupport.park();
				
        
			}
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			 
    
		}

	}


}