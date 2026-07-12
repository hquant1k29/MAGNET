public class GPTCloneBench  {

public void run ()  {
	
    synchronized (this)  {
		
        try  {
			
            while (true)  {
				
                System.out.println (info);
					
                wait ();
					
            
				}
        
			} catch (InterruptedException e)  {
			
        
			}
    
		}

	}


}