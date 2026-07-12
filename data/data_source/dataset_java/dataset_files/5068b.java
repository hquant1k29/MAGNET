public class GPTCloneBench  {

 public void run()  {
	
    int count = i;
		
    System.out.println(count);
		
    try  {
		
        cb.await();
			
        count = count + 3;
			
        Thread.sleep(1000);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}
    i = count;
		

	}


}