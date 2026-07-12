public class GPTCloneBench  {

public void run()  {
	
    for(int i=1;
		 i<50;
		 )  {
		
        synchronized(s)  {
			
            while(s.getState() != 3)  {
				
                try  {
					
                    s.wait();
						
                
					} catch (InterruptedException e) {
					
                    e.printStackTrace();
						
                
					}
            
				}
            System.out.println("t1 " + i);
				
            s.setState(1);
				
            s.notifyAll();
				
            i+=3;
				
        
			}
    
		}

	}


}