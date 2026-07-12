public class GPTCloneBench  {

 static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    Class<?> superClass = objClass.getSuperclass();
		
    if (superClass == Immutable.class && Modifier.isFinal(objClass.getModifiers()))  {
		
        Field[] objFields = objClass.getDeclaredFields();
			
        for (Field field : objFields)  {
			
            if (Modifier.isFinal(field.getModifiers()) && isValidFieldType(field.getType()))  {
				
                return true;
					
            
				}
        
			}
    
		}
    return false;
		

	}


}