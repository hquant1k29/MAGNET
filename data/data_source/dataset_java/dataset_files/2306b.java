public class GPTCloneBench  {

 public void run()  {
	
    Object syncObject = new Object();
		
    for (int i = 0;
		 i <= 10;
		 i+=2)  {
		
        synchronized (syncObject)  {
			
            try  {
				
                while (turn)  {
					
                    syncObject.wait();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace();
					
            
				} finally  {
				
                System.out.println(i);
					
                turn = false;
					
                syncObject.notifyAll();
					
            
				}
        
			}
    
		}

	}


}