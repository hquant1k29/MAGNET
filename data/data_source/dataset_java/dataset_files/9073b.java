public class GPTCloneBench  {

public void run()  {
	
    try  {
		
        Iterator<Integer> it = Arrays.asList(0, 1).iterator();
			        while (it.hasNext())  {
			
            System.out.println("tic");
				
            it.next();
				
        
			}
    
		} catch (Exception e)  {
		
        e.getStackTrace();
			
    
		}

	}


}