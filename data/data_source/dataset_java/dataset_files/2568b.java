public class GPTCloneBench  {

 public synchronized void run()  {
	
    int counter = 3;
		
    while (counter < 50)  {
		
        while (s.getState() != 2)  {
			
            synchronized (s) {
				
                try  {
					
                    s.wait();
						 
                
					} catch (InterruptedException e)  {
					
                    e.printStackTrace();
						   
                
					}
            
				}
        
			}        synchronized (s)  {
			
            if (s.getState() == 2)  {
				
                System.out.println("t3 " + counter);
					
            
				}            s.setState(3);
				 
            counter += 3;
				 
            s.notifyAll();
				
        
			}
    
		}

	}


}