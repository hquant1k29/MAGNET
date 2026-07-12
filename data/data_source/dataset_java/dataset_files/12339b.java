public class GPTCloneBench  {

public static void throwException (String className) throws Exception  {
	
    try  {
		
        Object obj = Class.forName(className).newInstance();
			
        if(obj instanceof Exception)
            throw (Exception)obj;
			
    
		} catch(ClassNotFoundException | InstantiationException | IllegalAccessException e)  {
		
        throw e;
			
    
		}

	}


}