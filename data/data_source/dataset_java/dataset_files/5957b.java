public class GPTCloneBench  {

static boolean isImmutable (Object obj)  {
	
    Class < ? > objClass = obj.getClass ();
		
    Class < ? > superClass = objClass.getSuperclass ();
		
    if (!Immutable.class.equals (superClass))  {
		
        return false;
			
    
		}
    if (!Modifier.isFinal(objClass.getModifiers()))  {
		
        return false;
			
    
		}
    for (int i = 0;
		
    i < objClass.getDeclaredFields().length;
		 i++)  {
		
        Field objFields = objClass.getDeclaredFields()[i];
			
        if (!Modifier.isFinal(objFields.getModifiers()) || !isValidFieldType(objFields.getType()))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}