public class GPTCloneBench  {

public void run()  {
	
    int i = 1;
		
    while(i < 50)  {
		
        synchronized (s)  {
			
            try {
				
                while(s.getState()!=3)
                    s.wait();
					
                System.out.println("t1 " + i);
					
                i+=3;
					
                s.setState(1);
					
            
				}catch(InterruptedException e) {
				                
                e.printStackTrace();
					
            
				}finally {
				
                s.notifyAll();
					
            
				}
        
			}
    
		}

	}


}