public class GPTCloneBench  {

 public void run()  {
	
    Object concurrency = new Object();
		
    for (int i = 0;
		 i <= 10;
		 i+=2)  {
		
        synchronized (concurrency)  {
			
            try  {
				
                while (turn)  {
					
                    concurrency.wait();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace();
					
            
				} finally  {
				
                System.out.println(i);
					
                turn = true;
					
                concurrency.notifyAll();
					
            
				}
        
			}
    
		}

	}


}