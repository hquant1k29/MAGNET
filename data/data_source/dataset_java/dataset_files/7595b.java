public class GPTCloneBench  {

public void print ()  {
	
    try  {
		
        waitForSemaphore.acquire ();
			
        IntStream.range(nextStartIdx, nextStartIdx + 5).mapToObj(i -> 
            String.format("%d -- %s", i, Thread.currentThread().getName())).forEachOrdered(System.out::println);
			
        nextStartIdx += 5;
			
        next.release();
			
    
		} catch (InterruptedException ie)  {
		
        Thread.currentThread().interrupt();
			
    
		}

	}


}