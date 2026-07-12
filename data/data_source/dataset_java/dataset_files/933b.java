public class GPTCloneBench  {

static void throwException (final String exClassName) throws CheckedException, UncheckedException  {
	
    Class < ? > clazz;
		
    try  {
		
        clazz = Class.forName (exClassName);
			
    
		} catch (ClassNotFoundException cnfe)  {
		
        throw new InternalError (exClassName, cnfe);
			
    
		}
    if (CheckedException.class.isAssignableFrom (clazz))  {
		
        throw (Exception) clazz.newInstance();
			
    
		} else if (UncheckedException.class.isAssignableFrom (clazz))  {
		
        throw (RuntimeException) clazz.newInstance();
			
    
		} else  {
		
        throw new InternalError (exClassName + " is not a valid exception");
			
    
		}

	}


}