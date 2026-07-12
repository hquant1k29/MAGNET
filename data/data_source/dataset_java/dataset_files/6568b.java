public class GPTCloneBench  {

 public void run()  {
	
    int sum = i;
		
    System.out.println(sum);
		
    try  {
		
        cb.await();
			
        sum = sum +3;
			
        Thread.sleep(1000);
			
    
		} catch (InterruptedException | BrokenBarrierException e)  {
		
        e.printStackTrace();
			
    
		}
    i = sum;
		

	}


}