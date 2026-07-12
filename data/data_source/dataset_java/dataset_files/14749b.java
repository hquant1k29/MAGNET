public class GPTCloneBench  {

public static void throwException(String className) throws Exception  {
	
    try  {
		
        Class<?> clazz = Class.forName(className);
			
        Object ex = clazz.newInstance();
			
        if (ex instanceof RuntimeException)  {
			
            throw (RuntimeException) ex;
				
        
			} else if (ex instanceof Exception)  {
			
            throw (Exception) ex;
				
        
			}
    
		} catch (Exception e)  {
		
        throw e;
			
    
		}

	}


}