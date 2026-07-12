public class GPTCloneBench  {

 public static void throwException(String className) 
throws ClassNotFoundException, 
       IllegalAccessException, 
       InstantiationException 
 {
	
    Class<?> clazz = Class.forName(className);
		
    if (clazz.equals(CheckedException.class))  {
		
        throw (CheckedException) clazz.newInstance();
			
    
		} else if (clazz.equals(UncheckedException.class))  {
		
        throw (UncheckedException) clazz.newInstance();
			
    
		} else  {
		
        throw new RuntimeException("Not a valid Exception type");
			
    
		}

	}


}