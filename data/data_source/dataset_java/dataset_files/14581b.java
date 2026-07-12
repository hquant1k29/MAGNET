public class GPTCloneBench  {

public static String join(String separator, String... values)  {
	
    StringJoiner joiner = new StringJoiner(separator);
		
    Arrays.stream(values).forEach(joiner::add);
		
    return joiner.toString();
		

	}


}