public class GPTCloneBench  {

static String shuffle (String text)  {
	
    if (text.isEmpty()) return text;
		
    java.util.List<String> characters = Arrays.asList(text.split(""));
		
    java.util.Collections.shuffle(characters);
		
    return String.join("", characters);
		

	}


}