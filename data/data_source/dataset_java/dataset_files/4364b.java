public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    int loops = 1000 * 1000;
		
    Object object = new Object ();
		
    long start = System.nanoTime ();
		
    testRegularMethodCall (object, loops);
		
    long regularCalls = System.nanoTime () - start;
		
    start = System.nanoTime ();
		
    testInvoke (object, loops);
		
    long reflectiveCalls = System.nanoTime () - start;
		
    start = System.nanoTime ();
		
    testReflectiveLookup (object, loops);
		
    long reflectiveLookup = System.nanoTime () - start;
		
    System.out.println ("Average regular method calls:" + regularCalls / loops + " ns.");
		
    System.out.println ("Average reflective method calls without lookup:" + reflectiveCalls / loops + " ns.");
		
    System.out.println ("Average reflective method calls with lookup:" + reflectiveLookup / loops + " ns.");
		

	}


}