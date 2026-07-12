public class GPTCloneBench  {

public static void throwException(String className) throws CheckedException, UncheckedException  {
	
    try  {
		
        throw ((Exception) Class.forName(className).newInstance());
			
    
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException e)  {
		
        throw new UncheckedException(e);
			
    
		} 

	}


}