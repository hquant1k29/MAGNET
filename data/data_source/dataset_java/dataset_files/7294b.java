public class GPTCloneBench  {

public void run ()  {
	
    for (int i = 0;
		 i <= 10;
		 i += 2)  {
		
        synchronized (o)  {
			
            try  {
				
                if(turn)  {
					
                    o.wait();
						
                
					} else  {
					
                    System.out.println(i);
						
                    turn = !turn;
						
                    o.notifyAll();
						
                
					}
            
				} catch (InterruptedException ie)  {
				
                ie.printStackTrace();
					
            
				}
        
			}
    
		}

	}


}