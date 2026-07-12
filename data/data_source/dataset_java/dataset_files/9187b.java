public class GPTCloneBench  {

 public static String shuffle(String text) {
	
    char[] characters = text.toCharArray();
		
    int len = characters.length;
		
    for(int i=0;
		 i<len;
		 i++) {
		
        int randIndex = (int)(Math.random() * len);
			
        char temp = characters[i];
			
        characters[i] = characters[randIndex];
			
        characters[randIndex] = temp;
			
    
		}
    return new String(characters);
		

	}


}