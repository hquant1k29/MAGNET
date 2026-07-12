public class GPTCloneBench  {

public void run()  {
	
    while(true)  {
		
        Object diamondObject = diamondObjects.take();
			
        String myOutput = myTask();
			
        diamondObjects.put(diamondObject);
			
        if(myOutput != null)  {
			
            int myCounter = counterOfOutput.addAndGet(1);
				
            System.out.println(myCounter);
				
            if(myCounter >= 100) break;
				
        
			}
    
		}

	}


}