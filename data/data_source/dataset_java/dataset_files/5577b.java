public class GPTCloneBench  {

public void running ()  {
	
    while (true)  {
		
        try  {
			
            Object expensiveObject = expensiveObjects.poll ();
				
            if (expensiveObject == null)  {
				
                break;
					
            
				}
            String output = task ();
				
            int counter = outputCount.getAndIncrement ();
				
            System.out.println (counter);
				
            if (output != null && counter >= 100)  {
				
                break;
					
            
				}
            expensiveObjects.offer (expensiveObject);
				
        
			} catch (InterruptedException e)  {
			
            System.out.println ("Error!");
				
        
			}
    
		}

	}


}