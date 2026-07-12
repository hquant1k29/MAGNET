public class GPTCloneBench  {

@Override
public void run ()  {
	
    for(int i = 0;
		 i < 100;
		 i++)  {
		
        Object obj = fetchExpensiveObject();
			
        String result = performTask();
			
        releaseExpensiveObject(obj);
			
        if( result != null )  {
			
            outputCounter.incrementAndGet();
				
            System.out.println(i);
				
        
			}
    
		}

	}


}