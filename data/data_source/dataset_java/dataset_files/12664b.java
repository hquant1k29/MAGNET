public class GPTCloneBench  {

 public static void throwException(String className) throws Exception {
	
	
	Class<?> exceptionClass = null;
		
	try  {
		
		exceptionClass = Class.forName(className);
				
	
		} catch (ClassNotFoundException e) {
		
		throw new IllegalArgumentException(e);
			
	
		}	if(CheckedException.class.isAssignableFrom(exceptionClass)) {
		
		throw (CheckedException) exceptionClass.getConstructor().newInstance();
			
	
		}
	else if (UncheckedException.class.isAssignableFrom(exceptionClass)) {
		
		throw (UncheckedException) exceptionClass.getConstructor().newInstance();
				
	
		}
	else  {
		
		throw new IllegalArgumentException("Not a valid exception type: " + className);
			
	
		}

	}


}