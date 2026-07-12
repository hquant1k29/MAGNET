public class GPTCloneBench  {

 static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    if (objClass != null && objClass.getSuperclass().equals(Immutable.class) && Modifier.isFinal(objClass.getModifiers()))  {
		
        Field[] objFields = objClass.getDeclaredFields();
			
        for (int i = 0;
			 i < objFields.length;
			 i++)  {
			
            if (!Modifier.isFinal(objFields[i].getModifiers()) || !isValidFieldType(objFields[i].getType()))  {
				
                return false;
					
            
				}
        
			}
        return true;
			
    
		} else  {
		
        return false;
			
    
		}

	}


}