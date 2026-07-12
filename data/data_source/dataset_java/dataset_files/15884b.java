public class GPTCloneBench  {

 public static String shuffle(String text) 
 {
	 
    List<Character> characters = new LinkedList<>();
		 
    for (char c : text.toCharArray())  {
		 
        characters.add(c);
			
    
		} 
     
    StringBuilder sb = new StringBuilder(text.length());
		 
    while (characters.size() != 0) 
     {
		
        int randPicker = (int) (Math.random() * characters.size());
			 
        sb.append(characters.remove(randPicker));
			 
    
		} 
     
    return sb.toString();
		 

	}


}