public class GPTCloneBench  {

 public static void main(String[] args) throws Exception  {
	
    int loops = 1000 * 1000;
		
    AnObject object = new AnObject ();
		
    long start;
		
    long regularCallTime;
		
    long reflectiveCallTime;
		
    long reflectiveLookupTime;
		
    
    start = System.nanoTime();
		
    invokeRegularMethod(object, loops);
		
    regularCallTime = System.nanoTime () - start;
		
    java.lang.reflect.Method method = AnObject.class.getDeclaredMethod ("getState");
		
    method.setAccessible (true);
		
    start = System.nanoTime ();
		
    invokeReflectiveMethod (object, loops, method);
		
    reflectiveCallTime = System.nanoTime () - start;
		    
    start = System.nanoTime ();
		      
    invokeReflectiveMethodWithLookUp (object, loops);
		 
    reflectiveLookupTime = System.nanoTime() - start;
		
    System.out.println ("Average regular method calls: " + regularCallTime / loops + " ns.");
		
    System.out.println ("Average reflective method calls without lookup: " + reflectiveCallTime / loops + " ns.");
		
    System.out.println ("Average reflective method calls with lookup: " + reflectiveLookupTime / loops + " ns.");
		

	}


}