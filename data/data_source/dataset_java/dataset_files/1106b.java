public class GPTCloneBench  {

 public void run()  {
	
    Object lockObject = new Object();
		
    for (int i = 0;
		 i <= 10;
		 i+=2)  {
		
        synchronized (lockObject)  {
			
            try  {
				
                while (turn)  {
					
                    lockObject.wait();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace();
					
            
				} finally  {
				
                System.out.println(i);
					
                turn = true;
					
                lockObject.notifyAll();
					
            
				}
        
			}
    
		}

	}


}