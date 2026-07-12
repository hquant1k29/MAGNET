public class GPTCloneBench  {

public static void throwException(String className) throws Exception  {
	
    try  {
		
        Class<?> clazz = Class.forName(className);
			
        throw (Exception) clazz.getConstructor().newInstance();
			
    
		} catch (Exception e)  {
		
        throw e;
			
    
		}

	}


}