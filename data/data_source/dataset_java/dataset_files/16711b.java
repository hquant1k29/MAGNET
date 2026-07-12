public class GPTCloneBench  {

 public static void throwException(String exClassName)  {
	
    try  {
		
        throw (Exception) Class.forName(exClassName).getConstructor().newInstance();
			
    
		} catch (Exception e)  {
		
        throw new RuntimeException(e);
			
    
		}

	}


}