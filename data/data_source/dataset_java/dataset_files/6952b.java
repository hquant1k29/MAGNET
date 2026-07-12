public class GPTCloneBench  {

 public synchronized void run ()  {
	
    while (true)  {
		
        System.out.println (info);
			
        try  {
			
            this.wait();
				
        
			} catch (InterruptedException e)  {
			
            e.printStackTrace();
				
        
			}
    
		}

	}


}