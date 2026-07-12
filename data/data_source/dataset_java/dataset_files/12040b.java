public class GPTCloneBench  {

public static String join(Object[] objects, String delimiter)  {
	
    return Stream.of(objects)
                 .map(Object::toString)
                 .reduce((s1, s2) -> s1 + delimiter + s2)
                 .orElse("");
		

	}


}