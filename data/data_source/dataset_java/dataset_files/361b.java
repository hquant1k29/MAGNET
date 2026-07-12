public class GPTCloneBench  {

 public void run ()  {
	try  {
		
        while (id != token % N)
            synchronized (lock)  {
			
                lock.wait ();
				
            
			}
        synchronized (lock)  {
			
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