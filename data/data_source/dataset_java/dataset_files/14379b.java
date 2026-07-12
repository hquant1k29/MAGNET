public class GPTCloneBench  {

public synchronized void run ()  {
	
    for(int i = 2;
		 i < 50;
		 i += 3)  {
		
        while(s.getState() != 1)  {
			
            synchronized(s) {
				
                s.wait();
					
            
				}  
        
			}
        synchronized(s) {
			
            System.out.println("t2 " + i);
				
            s.setState(2);
				
            s.notifyAll();
				
        
			}
    
		}

	}


}