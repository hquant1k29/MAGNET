public class GPTCloneBench  {

public static String merge(String... strings)  {
	
    final StringBuilder res = new StringBuilder();
		
    final int maxLen = Arrays.stream(strings).mapToInt(String::length).max().orElse(0);
		
    IntStream.range(0, maxLen).forEach(i -> Arrays.stream(strings).forEach(s ->  {
		
        if (i < s.length()) res.append(s.charAt(i));
			
    
		}));
		
    return res.toString();
		

	}


}