public class GPTCloneBench  {

  public void run ()  {
	try  {
		
        synchronized (lock)  {
			
            while (id != token % N)  {
				
                lock.wait ();
					
                continue;
					
            
				}
            for (int i = 0;
				
            i < 5;
				 i ++)  {
				
                System.out.println (id + " " + i);
					
                token ++;
					
                lock.notifyAll ();
					
            
				}
        
			}
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}