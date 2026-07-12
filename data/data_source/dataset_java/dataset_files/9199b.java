public class GPTCloneBench  {

 public void run()  {
	
    int value = i;
		
    System.out.println(value);
		
    try  {
		
        cb.await();
			
        value += 3;
			
        Thread.sleep(1000);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}
    i = value;
		

	}


}