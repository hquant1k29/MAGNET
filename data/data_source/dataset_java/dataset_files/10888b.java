public class GPTCloneBench  {

public static void throwException(String className) throws CheckedException, UncheckedException  {
	
    try  {
		
        Class exceptionClass = Class.forName(className);
			
        Object obj = exceptionClass.newInstance();
			
        if(obj instanceof CheckedException) {
			
            throw (CheckedException) obj;
				
        
			} else if(obj instanceof UncheckedException) {
			
            throw (UncheckedException) obj;
				
        
			}
    
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException e)  {
		
        throw new UncheckedException(e);
			
    
		}

	}


}