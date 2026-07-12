public class GPTCloneBench  {

 public void execute ()  {
	
    int counter = outputCount.get ();
		
    while (counter < 100)  {
		
        try  {
			
            Object expensiveObject = expensiveObjects.take ();
				
            String output = task ();
				
            expensiveObjects.put (expensiveObject);
				
            if (output != null)  {
				
                counter++;
					
                System.out.println (counter);
					
            
				}
        
			} catch (InterruptedException e)  {
			
            System.out.println ("Error!");
				
        
			}
        outputCount.set (counter);
			
    
		}

	}


}