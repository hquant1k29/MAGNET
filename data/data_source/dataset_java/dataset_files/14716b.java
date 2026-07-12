public class GPTCloneBench  {

public static < T extends Throwable > void throwException (String className) throws T  {
	
    try  {
		
        Class.clazz = Class.forName(className);
			
        throw clazz.asSubclass(Throwable.class).getConstructor().newInstance();
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}