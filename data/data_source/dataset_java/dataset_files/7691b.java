public class GPTCloneBench  {

public void print ()  {
	
    try  {
		
        waitForSemaphore.acquire ();
			
        IntStream.range(nextStartIdx, nextStartIdx + 5).forEach(i -> 
            System.out.println (String.format ("%d -- %s", i, Thread.currentThread ().getName ())));
			
        nextStartIdx += 5;
			
        next.release ();
			
    
		} catch (InterruptedException ie)  {
		
        Thread.currentThread ().interrupt ();
			
    
		}

	}


}