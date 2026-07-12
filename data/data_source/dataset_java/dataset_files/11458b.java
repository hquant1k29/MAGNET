public class GPTCloneBench  {

public void run()  {
	
    int i = 0;
		
    while(i < 100)  {
		
        Object pricyThing = priceyThings.take();
			
        String outputVal = job();
			
        priceyThings.put(pricyThing);
			
        if(outputVal != null)  {
			
            i = outputCounter.incrementAndGet();
				
            System.out.println(i);
				
        
			}
    
		}

	}


}