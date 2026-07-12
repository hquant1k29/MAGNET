public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
       new Thread(() ->  {
			
            for(int i = 0;
				 i < 2;
				 i++) {
				
                System.out.println("tac");
					
            
				}
        
			}).start();
			
    
		} catch (Exception e)  {
		
        e.getStackTrace ();
			
    
		}

	}


}