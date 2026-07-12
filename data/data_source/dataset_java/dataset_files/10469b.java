public class GPTCloneBench  {

public static String join(Object[] objects, String delimiter)  {
	
    return Arrays.stream(objects)
                 .map(Object::toString)
                 .collect(Collectors.joining(delimiter));
		

	}


}