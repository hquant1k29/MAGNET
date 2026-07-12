public class GPTCloneBench  {

public void run()  {
	
    for(int i=1;
		 i<50;
		 i+=3) 
     {
		
        synchronized(s) 
         {
			
            try 
             {
				
                while(s.getState() != 3) s.wait();
					
                System.out.println("t1 " + i);
					
                s.setState(1);
					
                s.notifyAll();
					
            
				} 
            catch (InterruptedException e) 
             {
				
                e.printStackTrace();
					
            
				}
        
			}
    
		}

	}


}