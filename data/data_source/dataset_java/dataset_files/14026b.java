public class GPTCloneBench  {

public static void throwException(String className) throws CheckedException, UncheckedException  {
	
    try  {
		
        throw (UncheckedException) (Class.forName(className).newInstance());
			
    
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException e)  {
		
        throw new CheckedException(e);
			
    
		}

	}


}