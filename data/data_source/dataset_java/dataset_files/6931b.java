public class GPTCloneBench  {

 static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    if (objClass != null && objClass.getSuperclass() == Immutable.class)  {
		
        if (!Modifier.isFinal(objClass.getModifiers()))  {
			
            return false;
				
        
			}
        Field[] objFields = objClass.getDeclaredFields();
			
        for (Field field : objFields)  {
			
            if (!Modifier.isFinal(field.getModifiers()) || !isValidFieldType(field.getType()))  {
				
                return false;
					
            
				}
        
			}
        return true;
			
    
		} else  {
		
        return false;
			
    
		}

	}


}