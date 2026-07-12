public class GPTCloneBench  {

 public static void throwException (String className) throws CheckedException, UncheckedException  {
	
    Class < ? > exceptionClass = null;
		
    try  {
		
        exceptionClass = Class.forName (className);
			
    
		} catch (ClassNotFoundException e)  {
		
        throw new IllegalArgumentException (e);
			
    
		} 
    try  {
		
        if (CheckedException.class.isAssignableFrom (exceptionClass))  {
			
            throw (CheckedException) exceptionClass.getConstructor().newInstance();
				
        
			} else if (UncheckedException.class.isAssignableFrom (exceptionClass))  {
			
            throw (UncheckedException) exceptionClass.getConstructor().newInstance();
				
        
			} else  {
			
            throw new IllegalArgumentException ("Not a valid exception type: " + exceptionClass.getName ());
				
        
			}
    
		} catch (NoSuchMethodException | InstantiationException | IllegalAccessException e)  {
		
        throw new IllegalStateException (e);
			
    
		}

	}


}