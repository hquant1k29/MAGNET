public class GPTCloneBench  {

public synchronized void run ()  {
	
    while (true)  {
		
        try  {
			
            System.out.println (info);
				
            wait ();
				
        
			} catch (InterruptedException e)  {
			
            break;
				
        
			}
    
		}

	}


}