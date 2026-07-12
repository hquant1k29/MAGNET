public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    while (makeMore)  {
		
        Leakee leakee = new Leakee (0);
			
        leakee.check ();
			
    
		}    while (true)  {
		
        long memory = Runtime.getRuntime ().freeMemory ();
			
        long totalMemory = Runtime.getRuntime ().totalMemory ();
			
        System.out.println ("memory=" + memory + " / " + totalMemory);
			
        Thread.sleep (1000);
			
    
		}

	}


}