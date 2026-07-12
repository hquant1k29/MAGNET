public class GPTCloneBench  {

 public static void main(String args[])throws Exception {
	
    int loopCount = 1000000;
		
    AnObject object = new AnObject();
		
    long start;
		
    long regularCalls;
		
    long reflectiveCalls;
		
    long reflectiveLookup;
		
    start = System.nanoTime();
		
    testMethodCall(object, loopCount);
		
    regularCalls = System.nanoTime() - start;
		
    //get method from class
    java.lang.reflect.Method method = AnObject.class.getDeclaredMethod("getState");
		
    method.setAccessible(true);
		
    start = System.nanoTime();
		
    testInvoke(object, loopCount, method);
		
    reflectiveCalls = System.nanoTime() - start;
		
    start = System.nanoTime();
		
    testGetMethodInvoke(object, loopCount);
		
    reflectiveLookup = System.nanoTime() - start;
		
    System.out.println("Average regular method calls: " + regularCalls/loopCount +" ns.");
		
    System.out.println("Average reflective method calls without lookup: "+ reflectiveCalls/loopCount +" ns.");
		
    System.out.println("Average reflective method calls with lookup: "+ reflectiveLookup/loopCount +" ns.");
		

	}


}