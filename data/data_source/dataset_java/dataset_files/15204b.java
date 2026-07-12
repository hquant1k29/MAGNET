public class GPTCloneBench  {

 public synchronized void run ()  {
	
    while (true)  {
		
        System.out.println (info);
			 
        synchronized(this)  {
			
            this.wait();
				
        
			}
    
		}

	}


}