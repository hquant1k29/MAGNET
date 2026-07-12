public class GPTCloneBench  {

 public void run()  {
	
    Object criticalSection = new Object();
		
    for (int i = 0;
		 i <= 10;
		 i+=2)  {
		
        synchronized (criticalSection)  {
			
            try  {
				
                while (turn)  {
					
                    criticalSection.wait();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace();
					
            
				} finally  {
				
                System.out.println(i);
					
                turn = false;
					
                criticalSection.notifyAll();
					
            
				}
        
			}
    
		}

	}


}