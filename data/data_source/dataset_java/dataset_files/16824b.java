public class GPTCloneBench  {

 static void throwException(String classname) throws CheckedException, UncheckedException {
	
    try  {
		
        Class.forName(classname).asSubclass(java.lang.Exception.class).newInstance().printStackTrace();
			
    
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}