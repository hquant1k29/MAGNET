public class GPTCloneBench  {

 public static String shuffle(String text) {
	
    char[] characters = text.toCharArray();
		
    for (int i = characters.length - 1;
		 i > 0;
		 i--) {
		
        int randIndex = (int)(Math.random() * i);
			
        char temp = characters[i];
			
        characters[i] = characters[randIndex];
			
        characters[randIndex] = temp;
			
    
		}
    return new String(characters);
		

	}


}