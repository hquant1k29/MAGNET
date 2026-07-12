public class GPTCloneBench  {

static boolean isImmutable(Object obj)  {
	
    Class<?> objClass = obj.getClass();
		
    return Stream.of(objClass.getAnnotations())
            .map(Annotation::annotationType)
            .anyMatch(Immutable.class::equals)
            && Modifier.isFinal(objClass.getModifiers()) 
            && Stream.of(objClass.getDeclaredFields())
            .allMatch(field -> Modifier.isFinal(field.getModifiers()) && isValidFieldType(field.getType()));
		

	}


}