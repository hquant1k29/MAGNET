public class GPTCloneBench  {

 public static String shuffle(String text) {
	
    char[] characters = text.toCharArray();
		
    int len = text.length();
		
    for(int i=0;
		 i<len;
		 i++) {
		
        int r = (int)(Math.random()*len);
			
        char temp = characters[i];
			
        characters[i] = characters[r];
			
        characters[r] = temp;
			
    
		}
    return new String(characters);
		 

	}


}