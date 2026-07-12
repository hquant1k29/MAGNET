public class GPTCloneBench  {

public synchronized void run ()  {
	
    int i = 2;
		
    do  {
		
        synchronized(s)  {
			
            while(s.getState() != 1)  {
				
                s.wait();
					
            
				}            if(s.getState() == 1) System.out.println("t2 " + i);
				            s.setState(2);
				
            i += 3;
				
            s.notifyAll();
				
        
			}
    
		} while(i < 50);
		

	}


}