public class GPTCloneBench  {

 public void run()  {
	
    Object controller = new Object();
		
    for (int i = 0;
		 i <= 10;
		 i+=2)  {
		
        synchronized (controller)  {
			
            try  {
				
                while (turn)  {
					
                    controller.wait();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace();
					
            
				} finally  {
				
                System.out.println(i);
					
                turn = false;
					
                controller.notifyAll();
					
            
				}
        
			}
    
		}

	}


}