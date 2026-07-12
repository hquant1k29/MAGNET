public class GPTCloneBench  {

 public void run()  {
	
    int num = i;
		
    System.out.println(num);
		
    try  {
		
        cb.await();
			
    
		} catch (BrokenBarrierException | InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}
    num += 3;
		
    try  {
		
        Thread.sleep(1000);
			
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}
    i = num;
		

	}


}