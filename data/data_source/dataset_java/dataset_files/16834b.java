public class GPTCloneBench  {

 static void throwException(String exClassName) throws Exception  {
	
    Class clazz = Class.forName(exClassName);
		
    Object obj = clazz.newInstance();
		
    if(obj instanceof CheckedException) {
		
        throw (CheckedException) obj;
			
    
		}else if(obj instanceof UncheckedException) {
		
        throw (UncheckedException) obj;
			
    
		}else {
		
         throw new IllegalArgumentException();
			
    
		}

	}


}