public class GPTCloneBench  {

 public static void main (String [] args) throws Exception  {
	
    int loopCount = 1000 * 1000;
		
    AnObject object = new AnObject ();
		
    long startTime;
		
    long elapsedTimeForRegularCalls;
		
    long elapsedTimeForReflectiveCalls;
		
    long elapsedTimeForMethodLookup;
		
    
    startTime = System.nanoTime ();
		
    object = testMethodCall (object, loopCount);
		 
    elapsedTimeForRegularCalls = System.nanoTime () - startTime;
		
    // get method from class
    java.lang.reflect.Method targetMethod = AnObject.class.getDeclaredMethod ("getState");
		
    targetMethod.setAccessible (true);
		
    startTime = System.nanoTime ();
		
    testInvoke (object, loopCount, targetMethod);
		
    elapsedTimeForReflectiveCalls = System.nanoTime () - startTime;
		    
    startTime = System.nanoTime ();
		      
    testGetMethodInvoke (object, loopCount);
		 
    elapsedTimeForMethodLookup = System.nanoTime () - startTime;
		
    System.out.println ("Average regular method calls: " + elapsedTimeForRegularCalls / loopCount + " ns.");
		
    System.out.println ("Average reflective method calls without lookup: " + elapsedTimeForReflectiveCalls / loopCount + " ns.");
		
    System.out.println ("Average reflective method calls with lookup: " + elapsedTimeForMethodLookup / loopCount + " ns.");
		

	}


}