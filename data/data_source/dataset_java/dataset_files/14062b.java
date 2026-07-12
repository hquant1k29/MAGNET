public class GPTCloneBench  {

 public static void throwException(String className) throws Exception  {
	
	    Class<?> exceptionClass = Class.forName(className);
		
	    if (CheckedException.class.isAssignableFrom(exceptionClass))  {
		
	      try  {
			
		throw exceptionClass.asSubclass(CheckedException.class).newInstance();
				
	      
			}
	      catch (IllegalAccessException | InstantiationException e)  {
			
		throw new IllegalStateException(e);
				
	      
			}
	    
		}
	    else if (UncheckedException.class.isAssignableFrom(exceptionClass))  {
		
	      try  {
			
		throw exceptionClass.asSubclass(UncheckedException.class).newInstance();
				
	      
			}
	      catch (IllegalAccessException | InstantiationException e)  {
			
		throw new IllegalStateException(e);
				
	      
			}
	    
		} 
	    else  {
		
	      throw new IllegalArgumentException("Not a valid exception type: " + className);
			
	    
		}

	}


}