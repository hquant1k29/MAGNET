public class GPTCloneBench  {

public static void throwException(String className) throws CheckedException, UncheckedException  {
	
    try  {
		
        Class<?> exceptionClass = Class.forName(className);
			
        throw (Exception) exceptionClass.newInstance();
			
    
		} catch (Exception e)  {
		
        throw new CheckedException(e);
			
    
		}

	}


}