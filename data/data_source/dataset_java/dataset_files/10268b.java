public class GPTCloneBench  {

public void run()  {
	
    int counter = 0;
		
    while(counter < 100) {
		
        Object lavishThing = lavishThings.borrow();
			
        String producedOutput = operation();
			
        lavishThings.returnBack(lavishThing);
			
        if(producedOutput != null)  {
			
            counter = outputsCount.increment();
				
            System.out.println(counter);
				
        
			}
    
		}

	}


}