public class GPTCloneBench  {

public static void throwException(String className) throws Exception  {
	
    try  {
		
        throw (Exception)Class.forName(className).newInstance();
			
    
		} catch(InstantiationException | IllegalAccessException | ClassNotFoundException e)  {
		
        throw e;
			
    
		}

	}


}