public class GPTCloneBench  {

 public static String shuffle(String text) {
	
    char[] characters = text.toCharArray();
		
    for(int i=0;
		 i<characters.length-1;
		 i++) {
		
        int r = (int)(Math.random() * (characters.length-i)) + i;
			
        char temp = characters[i];
			
        characters[i] = characters[r];
			
        characters[r] = temp;
			
    
		}
    return new String(characters);
		

	} 


}