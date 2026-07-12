public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    while (makeMore)  {
		
        Object o = new Leakee (0);
			
        ((Leakee)o).check ();
			
    
		}    while (true)  {
		
        Thread.sleep (1000);
			
        System.out.println ("memory=" + Runtime.getRuntime ().freeMemory () + " / " + Runtime.getRuntime ().totalMemory ());
			
    
		}

	}


}