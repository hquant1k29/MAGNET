public class GPTCloneBench  {

public void run()  {
	
    int i = 1;
		
    while(i < 50) {
		
        synchronized(s)  {
			
            try {
				
              while(s.getState() !=3)
                s.wait();
					
              System.out.println("t1 "+i);
					
              s.setState(1);
					
              i +=3;
					
              s.notifyAll();
					
            
				}catch(InterruptedException e) {
				
              e.printStackTrace();
					
            
				}
        
			}
    
		}

	}


}