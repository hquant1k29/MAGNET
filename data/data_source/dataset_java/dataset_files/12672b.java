public class GPTCloneBench  {

 static void throwException (final String exClassName) throws CheckedException, UncheckedException  {
	
    try  {
		
        if (Class.forName(exClassName).isAssignableFrom(CheckedException.class))  {
			
            throw (CheckedException)Class.forName(exClassName).newInstance();
				
        
			} else if(Class.forName(exClassName).isAssignableFrom(UncheckedException.class))  {
			
            throw (UncheckedException)Class.forName(exClassName).newInstance();
				
        
			}
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}