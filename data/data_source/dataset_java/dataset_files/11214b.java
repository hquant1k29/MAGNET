public class GPTCloneBench  {

public void run()  {
	
    for(int tempCounter = 0;
		 tempCounter < 100;
		)  {
		
        Object costlier = costlierObjects.get();
			
        String taskOutput = taskDoer();
			
        costlierObjects.store(costlier);
			
        if(taskOutput != null)  {
			
            tempCounter = outputAmount.addAndGet(1);
				
            System.out.println(tempCounter);
				
        
			}
    
		}

	}


}