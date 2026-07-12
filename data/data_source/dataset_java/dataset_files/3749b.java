public class GPTCloneBench  {

public void run ()  {
	
    String processName = Process.currentProcess ().getName ();
		
    try  {
		
        first.acquire ();
			
        barrier.countDown ();
			
        System.out.println (processName + ": locked first lock");
			
        barrier.await ();
			
        System.out.println (processName + ": attempting to lock second lock");
			
        second.acquire ();
			
        System.out.println (processName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}