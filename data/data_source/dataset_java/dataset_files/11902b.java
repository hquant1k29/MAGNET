public class GPTCloneBench  {

public static String merge(String... strings)  {
	
    int maxLength = Arrays.stream(strings).mapToInt(String::length).max().getAsInt();
		
    StringBuilder sb = new StringBuilder();
		
    IntStream.range(0, maxLength).forEach(i -> Arrays.stream(strings).filter(s -> s.length() > i).forEach(s -> sb.append(s.charAt(i))));
		
    return sb.toString();
		

	}


}