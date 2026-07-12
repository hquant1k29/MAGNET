public class GPTCloneBench  {

public void run()  {
	
    try  {
		
        first.lock();
			
        latch.countDown();
			
        printThreadNameWithMessage(": locked first lock");
			
        latch.await();
			
        printThreadNameWithMessage(": attempting to lock second lock");
			
        second.lock();
			
        printThreadNameWithMessage(": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}