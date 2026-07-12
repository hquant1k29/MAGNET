public class GPTCloneBench  {

  public void run ()  {
	int iterations;
		    try  {
		
        synchronized (lock)  {
			
            iterations = token + 5;
				
            while (token < iterations)  {
				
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