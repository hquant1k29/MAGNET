public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    return Arrays.stream(values).collect(Collectors.joining(separator));
		

	}


}