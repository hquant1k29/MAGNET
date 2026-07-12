public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException  {
	while(makeMore) {
		
	   Leakee leakageTest = new Leakee(0);
			
	   leakageTest.check();
			
	  
		}
	  while(true) {
		
	    System.out.println("Checking Memory = " + 
	    Runtime.getRuntime().freeMemory() + "/" + 
	    Runtime.getRuntime().totalMemory());
			
	    Thread.sleep(1000);
			
	  
		}

	}


}