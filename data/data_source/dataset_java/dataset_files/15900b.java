public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee leakedInspection = new Leakee(0);
			
	   checkLeaks(leakedInspection);
			
	  
		}
	  while(true) {
		
	    long freeMemory = Runtime.getRuntime().freeMemory();
			
	    long totalMemory = Runtime.getRuntime().totalMemory();
			
	    System.out.println("memory=" + freeMemory + "/" + totalMemory);
			
	    Thread.sleep(1000);
			
	  
		}

	}


}