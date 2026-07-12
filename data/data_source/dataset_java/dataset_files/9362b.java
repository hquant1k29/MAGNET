public class GPTCloneBench  {

 public static void throwException(String className) throws Exception  {
	
      Class<?> exceptionClass;
		
      try  {
		
         exceptionClass = Class.forName(className);
			
      
		} 
      catch (ClassNotFoundException e)  {
		
         throw new IllegalArgumentException(e);
			
      
		}
      if (CheckedException.class.isAssignableFrom(exceptionClass))  {
		
        throw (CheckedException) exceptionClass.newInstance();
			
      
		} else if (UncheckedException.class.isAssignableFrom(exceptionClass))  {
		
        throw (UncheckedException) exceptionClass.newInstance();
			
      
		} else  {
		
        throw new IllegalArgumentException("Not a valid exception type: " + className);
			
      
		}

	}


}