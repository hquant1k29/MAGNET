public class GPTCloneBench  {

public void print ()  {
	
    try  {
		
        waitForSemaphore.acquire ();
			
        for (int i = nextStartIdx;
			 i < (nextStartIdx + 5);
			 i ++)  {
			
            System.out.printf ("%d -- %s%n", i, Thread.currentThread ().getName ());
				
        
			}
        nextStartIdx += 5;
			
        next.release ();
			
    
		} catch (InterruptedException ie)  {
		
        Thread.currentThread ().interrupt ();
			
    
		}

	}


}