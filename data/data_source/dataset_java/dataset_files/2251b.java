public class GPTCloneBench  {

 public void executeTask ()  {
	
    int counter;
		
    while (true)  {
		
        try  {
			
            Object expensiveObject = expensiveObjects.take ();
				
            String output = task ();
				
            expensiveObjects.put (expensiveObject);
				
            if (output != null)  {
				
                counter = outputCount.incrementAndGet ();
					
                System.out.println (counter);
					
                if (counter >= 100)  {
					
                    break;
						
                
					}
            
				}
        
			} catch (InterruptedException e)  {
			
            System.out.println ("Error!");
				
        
			}
    
		}

	}


}