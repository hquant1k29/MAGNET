public class GPTCloneBench  {

public synchronized void run ()  {
	
    for(i = 2;
		 i < 50;
		 i += 3)  {
		
        synchronized (s) {
			
          while (s.getState() != 1) {
				
            s.wait();
					
          
				}
          System.out.println ("t2 " + i);
				
          s.setState(2);
				
          s.notifyAll();
				
        
			}  
    
		}

	}


}