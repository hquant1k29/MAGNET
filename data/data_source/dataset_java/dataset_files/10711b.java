public class GPTCloneBench  {

public static String shuffle(String text)  {
	
    List<Character> characters = text.chars()
                             .mapToObj(e -> (char) e)
                             .collect(Collectors.toList());
		
    Collections.shuffle(characters);
		
    StringBuilder shuffled = new StringBuilder(text.length());
		
    for (Character c : characters)  {
		
        shuffled.append(c);
			
    
		}
    return shuffled.toString();
		

	}


}