public class GPTCloneBench  {

 public void run()  {
	
    int orig = i;
		
    System.out.println(orig);
		
    try  {
		
        cb.await();
			
        orig += 3;
			
        Thread.sleep(1000);
			
    
		} catch (InterruptedException | BrokenBarrierException e)  {
		
        e.printStackTrace();
			
    
		}
    i = orig;
		  

	}


}