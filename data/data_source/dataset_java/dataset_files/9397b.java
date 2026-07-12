public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee leakChecking = new Leakee(0);
			
	   findLeaks(leakChecking);
			
	  
		}
	  while(true) {
		
	    System.out.println("Available Memory = " + 
	    Runtime.getRuntime().freeMemory() + "/" + 
	    Runtime.getRuntime().totalMemory());
			
	    Thread.sleep(1000);
			
	  
		}

	}


}