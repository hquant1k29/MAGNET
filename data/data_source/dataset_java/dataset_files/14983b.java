public class GPTCloneBench  {

public void run() {
	
    int counter;
		
    do {
		
        Object expensiveObj = houseOfExpensiveObjects.extract();
			
        String reaction = activity();
			
        houseOfExpensiveObjects.store(expensiveObj);
			
        if(reaction != null)  {
			
            counter = outputMeasurement.incrementAndGet();
				
            System.out.println(counter);
				
        
			}
    
		}while(counter < 100);
		

	}


}