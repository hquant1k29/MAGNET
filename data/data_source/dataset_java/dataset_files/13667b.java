public class GPTCloneBench  {

public void run ()  {
	
    synchronized (info) {
		
        while(true)  {
			
            try  {
				
                System.out.println (info);
					
                info.wait ();
					
            
				} catch (InterruptedException e)  {
				
            
				}
        
			}
    
		}

	}


}