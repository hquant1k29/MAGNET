public class GPTCloneBench  {

 static void throwException(String className) throws CheckedException, UncheckedException {
	
        try  {
		
        Class clazz = Class.forName(className);
			
        if (CheckedException.class.isAssignableFrom(clazz) || UncheckedException.class.isAssignableFrom(clazz)) {
			
                throw (Exception) clazz.newInstance();
				
            
			}
        
		} catch (Exception e) {
		
        throw new RuntimeException(e);
			
        
		}

	}


}