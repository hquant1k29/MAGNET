public class GPTCloneBench  {

 
public void run()  {
	
    int i = 0;
		
    while(i < 100)  {
		
        Object richObj = richObjects.loan();
			
        String taskResult = executeTask();
			
        richObjects.giveBack(richObj);
			
        if(taskResult != null)  {
			
            i = resultCounter.increaseAndGet();
				
            System.out.println(i);
				
        
			}
    
		}

	}


}