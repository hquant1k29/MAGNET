public class GPTCloneBench  {

public void print()  {
	
    try  {
		
        waitForSemaphore.acquire();
			
        int init = nextStartIdx;
			
        for(int i = 0;
			 i < 5;
			 i++)  {
			
            System.out.println(String.format("%d -- %s", i + init, Thread.currentThread().getName()));
				
        
			}
        nextStartIdx += 5;
			
        next.release();
			
    
		} catch(InterruptedException ie)  {
		
        Thread.currentThread().interrupt();
			
    
		}

	}


}