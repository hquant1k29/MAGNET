public class GPTCloneBench  {

 public void run()  {
	
    int output = i;
		
    System.out.println(output);
		
    try  {
		
        cb.await();
			
    
		} catch (InterruptedException | BrokenBarrierException e)  {
		
        e.printStackTrace();
			
    
		}
    output += 3;
		
    try  {
		
        Thread.sleep(1000);
			
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}
    i = output;
		

	}


}