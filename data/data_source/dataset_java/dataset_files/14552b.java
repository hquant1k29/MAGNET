public class GPTCloneBench  {

public static void throwException(String className) throws CheckedException, UncheckedException  {
	
    Class<?> exceptionClass;
		
    try  {
		
        exceptionClass = Class.forName(className);
			
    
		} catch (ClassNotFoundException e)  {
		
        throw new CheckedException(e);
			
    
		}
    throwExceptionFromClass(exceptionClass);
		

	}


}