public class GPTCloneBench  {

  public void run ()  {
	try  {
		
        synchronized (lock)  {
			
            while (true)  {
				
                while (id != token % N) lock.wait ();
					
                if(token >= N * 5) break;
					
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