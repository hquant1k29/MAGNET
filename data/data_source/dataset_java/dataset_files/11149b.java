public class GPTCloneBench  {

static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    return Arrays.stream(objClass.getAnnotations()).anyMatch(annotation -> Immutable.class.equals(annotation.annotationType()))
            && Modifier.isFinal(objClass.getModifiers()) 
            && Arrays.stream(objClass.getDeclaredFields())
                .allMatch(field -> Modifier.isFinal(field.getModifiers()) && isValidFieldType(field.getType()));
		

	}


}