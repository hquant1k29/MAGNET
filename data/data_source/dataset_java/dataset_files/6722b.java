public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee investigateMemoryLeaks = new Leakee(0);
			
	   investigateMemoryLeaks.check();
			
	  
		}
	  while(true) {
		
	    System.out.println("Free Memory Status = " + 
	    Runtime.getRuntime().freeMemory() + "/" + 
	    Runtime.getRuntime().totalMemory());
			
	    Thread.sleep(1000);
			
	  
		}

	}


}