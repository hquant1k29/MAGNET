public class GPTCloneBench  {

public static void throwException (String className) throws CheckedException, UncheckedException  {
	
    Class<?> exceptionClass = getExceptionClass(className);
		
    if (CheckedException.class.isAssignableFrom (exceptionClass))  {
		
        throw getExceptionInstance (CheckedException.class, exceptionClass);
			
    
		} else if (UncheckedException.class.isAssignableFrom (exceptionClass))  {
		
        throw getExceptionInstance (UncheckedException.class, exceptionClass);
			
    
		} else  {
		
        throw new IllegalArgumentException ("Not a valid exception type: " + exceptionClass.getName ());
			
    
		}

	}


}