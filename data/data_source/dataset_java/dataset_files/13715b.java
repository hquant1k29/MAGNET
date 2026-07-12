public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    return values.length == 0 ? "" : Arrays.asList(values).stream().reduce((a, b) -> a + separator + b).get();
		

	}


}