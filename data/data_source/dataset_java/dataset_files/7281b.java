public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee memoryLeaksInspection = new Leakee(0);
			
	   memoryLeaksInspection.check();
			
	  
		}
	  while(true) {
		
	    System.out.println("Checking memory=" + 
	    Runtime.getRuntime().freeMemory() + " / " + 
	    Runtime.getRuntime().totalMemory());
			
	    Thread.sleep(1000);
			
	  
		}

	}


}