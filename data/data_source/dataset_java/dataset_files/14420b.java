public class GPTCloneBench  {

public void run()  {
	
    for (int val=0;
		val<100;
		val++) {
		
        Object priceyUnit = priceyUnits.queue();
			
        String getOutput = executeTask();
			
        priceyUnits.enqueue(priceyUnit);
			
        if (getOutput !=null) {
			
            val =outputNo.incrementAndGet();
				
            System.out.println(val);
				
        
			}
    
		}

	}


}