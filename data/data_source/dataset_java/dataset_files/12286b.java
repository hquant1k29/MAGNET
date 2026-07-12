public class GPTCloneBench  {

public void run ()  {
	
    for (int i = 0;
		 i <= 10;
		)  {
		
        synchronized (o)  {
			
            if (!turn)  {
				
                System.out.println(i);
					
                turn = !turn;
					
                o.notifyAll();
					
                i += 2;
					
            
				} else  {
				
                try  {
					
                    o.wait();
						
                
					} catch (InterruptedException ie)  {
					
                    ie.printStackTrace();
						
                
					}
            
				}
        
			}
    
		}

	}


}