public class GPTCloneBench  {

public void run()  {
	
    synchronized(cb)  {
		
        System.out.println(i);
			
        try  {
			
            cb.await();
				
            i += 3;
				
        
			} catch(InterruptedException|BrokenBarrierException e)  {
			
            e.printStackTrace();
				
        
			} finally  {
			
            try  {
				
                Thread.sleep(1000);
					
            
				} catch (InterruptedException e)  {
				
                e.printStackTrace();
					
            
				}
        
			}
    
		}

	}


}