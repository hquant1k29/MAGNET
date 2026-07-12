public class GPTCloneBench  {

public void run ()  {
	
    synchronized(this)  {
		
        System.out.println (i);
			
        try  {
			
            cb.await ();
				
            i = i + 3;
				
            Thread.sleep (1000);
				
        
			} catch (InterruptedException | BrokenBarrierException e)  {
			
            e.printStackTrace ();
				
        
			}
    
		}

	}


}