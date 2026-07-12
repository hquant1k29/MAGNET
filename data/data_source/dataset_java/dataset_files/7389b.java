public class GPTCloneBench  {

  public void run ()  {
	int iterations;
		    try  {
		
        synchronized (lock)  {
			
            iterations = token + N * 5;
				
            while (token < iterations)  {
				
                while (id != token % N) lock.wait ();
					
                System.out.println (id + " " + token/N);
					
                token ++;
					
                lock.notifyAll ();
					
            
				}
        
			}
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}