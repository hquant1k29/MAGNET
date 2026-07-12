public class GPTCloneBench  {

 public synchronized void run ()  {
	
    try  {
		
        while (true)  {
			
            System.out.println (info);
				 
            synchronized (info)  {
				
                info.wait();
					
            
				}
        
			}
    
		} catch (Exception e)  {
		
		}

	}


}