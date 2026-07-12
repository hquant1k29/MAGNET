public class GPTCloneBench  {

static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    return objClass.getAnnotation(Immutable.class) != null
            && Modifier.isFinal(objClass.getModifiers()) 
            && Arrays.stream(objClass.getDeclaredFields())
            .allMatch(field -> Modifier.isFinal(field.getModifiers()) && isValidFieldType(field.getType()));
		

	}


}