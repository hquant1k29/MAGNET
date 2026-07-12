public class GPTCloneBench  {

  public static void main (String [] args) throws Exception  {
	
    int loopCount = 1000 * 1000;
		
    AnObject object = new AnObject ();
		
    long startTime;
		
    long regularCallTime;
		
    long reflectiveCallTime;
		
    long reflectiveLookupTime;
		
    
    startTime = System.nanoTime ();
		
    testMethodCall (object, loopCount);
		 
    regularCallTime = System.nanoTime () - startTime;
		
    // get method from class
    java.lang.reflect.Method targetMethod = AnObject.class.getDeclaredMethod ("getState");
		
    targetMethod.setAccessible (true);
		
    startTime = System.nanoTime ();
		
    testInvoke (object, loopCount, targetMethod);
		
    reflectiveCallTime = System.nanoTime () - startTime;
		    
    startTime = System.nanoTime ();
		      
    testGetMethodInvoke (object, loopCount);
		 
    reflectiveLookupTime = System.nanoTime () - startTime;
		
    System.out.println ("Average regular method calls: " + regularCallTime / loopCount + " ns.");
		
    System.out.println ("Average reflective method calls without lookup: " + reflectiveCallTime / loopCount + " ns.");
		
    System.out.println ("Average reflective method calls with lookup: " + reflectiveLookupTime / loopCount + " ns.");
		

	}


}