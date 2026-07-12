public class GPTCloneBench  {

 public void run()  {
	
    int i = 2;
		
    while (i < 50)  {
		
        while (s.getState() != 1)  {
			
            try  {
				
                synchronized (s)  {
					
                    s.wait();
						
                
					}
            
				} catch (InterruptedException e)  {
				
                System.err.println(e);
					
            
				}
        
			}
        synchronized (s)  {
			
            System.out.println("t2 " + i);
				
            s.setState(2);
				
            i = i + 3;
				
            s.notifyAll();
				
        
			}
    
		}

	}


}