public class GPTCloneBench  {

static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    if (!Immutable.class.equals(objClass.getAnnotations()[0].annotationType()))  {
		
        return false;
			
    
		}
    return Modifier.isFinal(objClass.getModifiers()) &&
            Arrays.stream(objClass.getDeclaredFields()).allMatch(field -> Modifier.isFinal(field.getModifiers()));
		

	}


}