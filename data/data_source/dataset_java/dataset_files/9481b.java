public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee findLeaks = new Leakee(0);
			
	   inspections(findLeaks);
			
	  
		}
	  while(true) {
		
	    System.out.println("Free memory = " + 
	    Runtime.getRuntime().freeMemory() + "/" + 
	    Runtime.getRuntime().totalMemory());
			
	    Thread.sleep(1000);
			
	  
		}

	}


}