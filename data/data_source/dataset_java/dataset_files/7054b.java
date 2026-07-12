public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee checkLeaking = new Leakee(0);
			
	   loggingLeaks(checkLeaking);
			
	  
		}
	  while(true) {
		
	    System.out.println("Remaining free memory: " + 
	    Runtime.getRuntime().freeMemory() + "/" + 
	    Runtime.getRuntime().totalMemory());
			
	    Thread.sleep(1000);
			
	  
		}

	}


}