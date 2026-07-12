public class GPTCloneBench  {

public void run()  {
	
    int i = 1;
		
    while(i < 50)  {
		
        synchronized (s)  {
			
            while(s.getState() != 3) {
				
                try {
					
                    s.wait();
						
                
					} catch(InterruptedException e) {
					
                    e.printStackTrace();
						
                
					}
            
				}
            if(i<50) {
				
                System.out.println("t1 "+i);
					
                s.setState(1);
					
                i+= 3;
					
                s.notifyAll();
					
            
				}
        
			}
    
		}

	}


}