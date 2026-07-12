public class GPTCloneBench  {

@Override
public void run()  {
	
    int counter;
		
    do  {
		
        Object costlyObject = costlyObjects.take();
			
        String aTask = perform();
			
        costlyObjects.add(costlyObject);
			
        if(aTask != null)  {
			
            counter = outputCounter.increment();
				
            System.out.println(counter);
				
        
			}
    
		} while (counter < 100);
		

	}


}