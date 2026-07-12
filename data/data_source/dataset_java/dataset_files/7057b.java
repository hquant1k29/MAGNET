public class GPTCloneBench  {

  public void run ()  {
	
try  {
		
        synchronized (lock)  {
			
            for (int i = 0;
				
            i < 5;
				 i ++)  {
				
                if(!(id == token % N))  {
					
                    lock.wait ();
						
                    continue;
						
                
					}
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