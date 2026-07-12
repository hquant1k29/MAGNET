public class GPTCloneBench  {

 public void run ()  {
	 try  {
		
        synchronized (lock)  {
			
            while (token < N*5)  {
				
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