public class GPTCloneBench  {

public void print ()  {
	
    try  {
		
        waitForSemaphore.acquire ();
			
        int offset = 0;
			
        for (int i = nextStartIdx;
			 i < (nextStartIdx + 5);
			 i ++)  {
			
            System.out.println ((i + offset) + " -- " + Thread.currentThread ().getName ());
				
            offset++;
				
        
			}
        nextStartIdx += 5;
			
        next.release ();
			
    
		} catch (InterruptedException ie)  {
		
        Thread.currentThread ().interrupt ();
			
    
		}

	}


}