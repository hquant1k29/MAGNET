public class GPTCloneBench  {

 static void throwException(String exClassName) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
	
    Class exClass = Class.forName(exClassName);
		
    Exception exception;
		
    if(CheckedException.class.isAssignableFrom(exClass)) {
		
        exception = ((CheckedException)exClass.newInstance());
			
    
		}else if(UncheckedException.class.isAssignableFrom(exClass)) {
		
        exception = ((UncheckedException)exClass.newInstance());
			
    
		}else {
		
         throw new ClassNotFoundException();
			
    
		}
    throw exception;
		

	}


}