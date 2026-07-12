public class GPTCloneBench  {

// Implementation 7
public void type(String text)  {
	
    List<Character> characters = text.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
		
    for (char c : characters)  {
		
        if (c <= 31 || c == 129)  {
			
            pressControlKey(c);
				
        
			} else  {
			
            typeAsciiCode(c);
				
        
			}
    
		}

	}


}