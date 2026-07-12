public class GPTCloneBench  {

static String shuffle (String text)  {
	
    List<Character> characters = new ArrayList<>();
		
    for (char c : text.toCharArray())  {
		
        characters.add(c);
			
    
		}
    Collections.shuffle(characters);
		
    StringBuilder sb = new StringBuilder();
		
    for (char c : characters)  {
		
        sb.append(c);
			
    
		}
    return sb.toString();
		

	}


}