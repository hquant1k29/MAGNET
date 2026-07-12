public class GPTCloneBench  {

public static void throwException(String className) throws CheckedException, UncheckedException  {
	
    try  {
		
        Class exceptionClass = Class.forName(className);
			
        exceptionClass.asSubclass(Exception.class).getConstructor().newInstance();
			
    
		} catch (Exception e)  {
		
        throw new UncheckedException(e);
			
    
		}

	}


}