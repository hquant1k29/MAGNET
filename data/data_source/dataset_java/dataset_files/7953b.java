public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        synchronized (lock)  {
			
            int i = 0;
				
            do  {
				
                while (id != token % N) lock.wait ();
					
                System.out.println (id + " " + i);
					
                token ++;
					
                i ++;
					
                lock.notifyAll ();
					
            
				} while (i < 5);
				
        
			}
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}