public class GPTCloneBench  {

public static void throwException (String className) throws Exception  {
	
    try  {
		
        Class.forName(className).getConstructor().newInstance();
			
    
		} catch(ClassNotFoundException e)  {
		
        throw e;
			
    
		} catch(Exception e)  {
		
        throw e;
			
    
		}

	}


}