public class GPTCloneBench  {

public static void throwException (String className) throws CheckedException, UncheckedException  {
	
    Class < ? > exceptionClass;
		
    try  {
		
        exceptionClass = Class.forName (className);
			
    
		} catch (ClassNotFoundException e)  {
		
        throw new IllegalArgumentException (e);
			
    
		}
    if (CheckedException.class.isAssignableFrom (exceptionClass))  {
		
        try  {
			
            throw exceptionClass.asSubclass (CheckedException.class).newInstance ();
				
        
			} catch (InstantiationException | IllegalAccessException e)  {
			
            throw new IllegalStateException (e);
				
        
			}
    
		} else if (UncheckedException.class.isAssignableFrom (exceptionClass))  {
		
		try  {
			
            throw exceptionClass.asSubclass (UncheckedException.class).newInstance ();
				
        
			} catch (InstantiationException | IllegalAccessException e)  {
			
            throw new IllegalStateException (e);
				
        
			}
    
		} else  {
		
        throw new IllegalArgumentException ("Not a valid exception type: " + exceptionClass.getName ());
			
    
		}

	}


}