public class GPTCloneBench  {

static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    if (!objClass.isAnnotationPresent(Immutable.class))  {
		
        return false;
			
    
		}
    if (!Modifier.isFinal(objClass.getModifiers()))  {
		
        return false;
			
    
		}
    return Arrays.stream(objClass.getDeclaredFields())
                .allMatch(field -> Modifier.isFinal(field.getModifiers()));
		

	}


}