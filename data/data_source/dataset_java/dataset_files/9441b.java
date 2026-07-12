public class GPTCloneBench  {

  public void run ()  {
	int limit;
		    try  {
		
        synchronized (lock)  {
			
            limit = N*5;
				
            for ( ;
				 token < limit ;
				 )  {
				
                while (id != token % N) lock.wait ();
					
                System.out.println (id + " " + token/N);
					
                token += N;
					
                lock.notifyAll ();
					
            
				}
        
			}
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}