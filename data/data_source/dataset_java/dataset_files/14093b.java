public class GPTCloneBench  {

public void run ()  {
	
    System.out.println (++i);
		
    try  {
		
        cb.await ();
			
        i += 2;
			
        Thread.sleep (1000);
			
    
		} catch (InterruptedException | BrokenBarrierException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}