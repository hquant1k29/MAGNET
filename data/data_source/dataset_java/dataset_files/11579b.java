public class GPTCloneBench  {

public void run()  {
	
    System.out.println(i++);
		
    try  {
		
        Thread.sleep(1000);
			
        cb.await();
			
    
		} catch(InterruptedException | BrokenBarrierException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}