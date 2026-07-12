public class GPTCloneBench  {

 public void run()  {
	
    int j = i;
		
    System.out.println(j);
		
    cb.await();
		
    j += 3;
		
    try  {
		
        Thread.sleep(1000);
			
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}
    i = j;
		  

	}


}