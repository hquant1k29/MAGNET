public class GPTCloneBench  {

public static String join(Object[] objects, String delimiter)  {
	
    return IntStream.range(0, objects.length)
                    .mapToObj(i -> objects[i].toString())
                    .collect(Collectors.joining(delimiter));
		

	}


}