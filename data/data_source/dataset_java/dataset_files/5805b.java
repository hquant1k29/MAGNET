public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        while (true)  {
			
            synchronized (this)  {
				
                System.out.println (info);
					
                wait ();
					
            
				}
        
			}
    
		} catch (Exception e)  {
		
    
		}

	}


}