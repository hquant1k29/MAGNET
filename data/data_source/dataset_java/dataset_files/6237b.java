public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        Iterator<Integer> iterator = Arrays.asList(0, 1).iterator();
			
        while(iterator.hasNext())  {
			
            System.out.println("tic");
				
            iterator.next();
				
        
			}
    
		} catch (Exception e)  {
		
        e.getStackTrace ();
			
    
		}

	}


}