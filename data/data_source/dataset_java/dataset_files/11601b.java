public class GPTCloneBench  {

public static String shuffle(String text)  {
	
    List<Character> charsList = text.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
		
    java.util.Collections.shuffle(charsList);
		
    return charsList.stream().map(String::valueOf).collect(Collectors.joining());
		

	}


}