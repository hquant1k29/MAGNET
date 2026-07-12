public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee leakedMemory = new Leakee(0);
			
	   checkResult(leakedMemory);
			
	  
		}
	  while(true) {
		
	    System.out.println("Total free memory: " + 
	    Runtime.getRuntime().freeMemory() + "/" + 
	    Runtime.getRuntime().totalMemory());
			
	    Thread.sleep(1000);
			
	  
		}

	}


}