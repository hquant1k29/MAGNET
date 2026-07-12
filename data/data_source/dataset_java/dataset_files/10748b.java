public class GPTCloneBench  {

public static void throwException (String className) throws CheckedException, UncheckedException  {
	
    try  {
		
        Class<? extends Throwable> clazz = (Class<? extends Throwable>) Class.forName(className);
			
        Throwable t = clazz.getDeclaredConstructor().newInstance();
			
        if (t instanceof RuntimeException)
            throw (UncheckedException) t;
			
        else
            throw (CheckedException) t;
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}