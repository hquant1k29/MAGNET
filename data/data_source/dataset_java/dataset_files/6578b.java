public class GPTCloneBench  {

 public synchronized void run ()  {
	
    try  {
		
        while (true)  {
			
            System.out.println (info);
				 
            synchronized(this)  {
				
                this.wait();
					
            
				}
        
			}
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			 
    
		}

	}


}