public class GPTCloneBench  {

public void print ()  {
	
    try  {
		
        waitForSemaphore.acquire ();
			
        int start = nextStartIdx;
			
        for (int i = 0;
			
        i < 20;
			 i += 2)  {
			
            System.out.println (String.format ("%d -- %s", i + start, Thread.currentThread ().getName ()));
				
        
			}
        nextStartIdx += 10;
			
        next.release ();
			
    
		} catch (InterruptedException ie)  {
		
        Thread.currentThread ().interrupt ();
			
    
		}

	}


}